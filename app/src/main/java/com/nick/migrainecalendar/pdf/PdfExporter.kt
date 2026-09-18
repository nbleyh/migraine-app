package com.nick.migrainecalendar.pdf

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.nick.migrainecalendar.data.Period
import com.nick.migrainecalendar.data.Profile
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

/**
 * Renders one landscape page per month, matching the layout of the algesiologikum
 * paper headache diary: one row per day of the month running down the page, and
 * columns running across for Migräne/Spannungsschmerz, the 24 hourly pain-intensity
 * columns, the other symptom flags, Sonstiges, Medikamente and Pille/Periode.
 *
 * A day can have several periods (e.g. two separate headache episodes); their values
 * are aggregated per day for the table (Sonstiges/Medikamente joined, hourly pain taken
 * from whichever period covers that hour).
 */
object PdfExporter {

    private const val PAGE_WIDTH = 842
    private const val PAGE_HEIGHT = 595
    private const val MARGIN = 24f
    private const val DATE_COL_WIDTH = 22f
    private const val NARROW_COL_WIDTH = 16f
    private const val HOUR_COL_WIDTH = 15f
    private const val NOTES_COL_WIDTH = 120f
    private const val MEDICATION_COL_WIDTH = 190f
    private const val MIN_groupHeaderHeight = 34f
    private const val HOUR_NUMBER_HEADER_HEIGHT = 12f
    private const val ROTATED_LABEL_PADDING = 6f

    private val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    /**
     * One column of the table; [rotatedHeader] columns draw their label reading bottom-to-top.
     * [summable] columns get a computed total (count of days with a non-empty value) in the
     * summary row at the bottom of the table.
     */
    private sealed class Column(
        val label: String,
        val width: Float,
        val rotatedHeader: Boolean = true,
        val summable: Boolean = false,
    ) {
        abstract fun valueFor(day: Int, periods: List<Period>): String

        object Datum : Column("Datum", DATE_COL_WIDTH) {
            override fun valueFor(day: Int, periods: List<Period>) = "$day."
        }

        object Migraene : Column("Migräne", NARROW_COL_WIDTH, summable = true) {
            override fun valueFor(day: Int, periods: List<Period>) = if (periods.isNotEmpty()) "X" else ""
        }

        class Blank(label: String, summable: Boolean = false) : Column(label, NARROW_COL_WIDTH, summable = summable) {
            override fun valueFor(day: Int, periods: List<Period>) = ""
        }

        class HourlyPain(val hour: Int) : Column(hour.toString(), HOUR_COL_WIDTH, rotatedHeader = false) {
            override fun valueFor(day: Int, periods: List<Period>): String =
                periods.lastOrNull { hour in it.startHour..it.endHour }?.painLevel?.toString() ?: ""
        }

        object Notes : Column("Sonstiges", NOTES_COL_WIDTH, rotatedHeader = false) {
            override fun valueFor(day: Int, periods: List<Period>): String =
                periods.mapNotNull { it.notes.ifBlank { null } }.joinToString("; ")
        }

        object Medication : Column("Medikamente Name – Anzahl – Uhrzeit", MEDICATION_COL_WIDTH, rotatedHeader = false) {
            override fun valueFor(day: Int, periods: List<Period>): String =
                periods.mapNotNull { period ->
                    val name = period.medicationName
                    val time = period.medicationTime
                    if (name != null && time != null) "$name – 1 – $time:00" else null
                }.joinToString("; ")
        }
    }

    private fun buildColumns(): List<Column> = buildList {
        add(Column.Datum)
        add(Column.Migraene)
        add(Column.Blank("Spannungsschmerz", summable = true))
        for (hour in 1..24) add(Column.HourlyPain(hour))
        add(Column.Blank("Übelkeit", summable = true))
        add(Column.Blank("Erbrechen", summable = true))
        add(Column.Blank("Lichtempfindlichkeit", summable = true))
        add(Column.Blank("Lärmempfindlichkeit", summable = true))
        add(Column.Notes)
        add(Column.Medication)
        add(Column.Blank("Pille / Periode"))
    }

    fun export(profile: Profile, periods: List<Period>): PdfDocument {
        val document = PdfDocument()
        val byMonth = periods.groupBy { YearMonth.from(it.date) }.toSortedMap()

        byMonth.entries.forEachIndexed { index, (yearMonth, monthPeriods) ->
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, index + 1).create()
            val page = document.startPage(pageInfo)
            drawMonthPage(page.canvas, profile, yearMonth, monthPeriods)
            document.finishPage(page)
        }
        return document
    }

    private fun drawMonthPage(
        canvas: Canvas,
        profile: Profile,
        yearMonth: YearMonth,
        monthPeriods: List<Period>,
    ) {
        val periodsByDay = monthPeriods.groupBy { it.date.dayOfMonth }
        val daysInMonth = yearMonth.lengthOfMonth()

        val headerPaint = Paint().apply { textSize = 11f; isAntiAlias = true; isFakeBoldText = true }
        val groupLabelPaint = Paint().apply { textSize = 6f; isAntiAlias = true; textAlign = Paint.Align.CENTER }
        val labelPaint = Paint().apply { textSize = 6f; isAntiAlias = true }
        val labelCenterPaint = Paint().apply { textSize = 6f; isAntiAlias = true; textAlign = Paint.Align.CENTER }
        val cellPaint = Paint().apply { textSize = 6f; isAntiAlias = true }
        val cellCenterPaint = Paint().apply { textSize = 6f; isAntiAlias = true; textAlign = Paint.Align.CENTER }
        val linePaint = Paint().apply { strokeWidth = 0.5f; color = Color.BLACK }
        val boldLinePaint = Paint().apply { strokeWidth = 1.4f; color = Color.BLACK }

        var y = MARGIN
        val birthDate = profile.geburtsdatum?.format(dateFormatter) ?: ""
        canvas.drawText("${profile.vorname} ${profile.nachname}, geb. am $birthDate".trim(), MARGIN, y, headerPaint)
        y += 14f
        val monthName = yearMonth.month.getDisplayName(TextStyle.FULL, Locale.GERMAN)
        canvas.drawText("Monat: $monthName     Jahr: ${yearMonth.year}", MARGIN, y, headerPaint)
        y += 12f

        val tableTop = y
        val tableLeft = MARGIN
        val columns = buildColumns()
        val tableWidth = columns.sumOf { it.width.toDouble() }.toFloat()
        val longestRotatedLabelWidth = columns.filter { it.rotatedHeader }
            .maxOf { labelPaint.measureText(it.label) }
        val groupHeaderHeight = maxOf(MIN_groupHeaderHeight, longestRotatedLabelWidth + ROTATED_LABEL_PADDING)
        val headerHeight = groupHeaderHeight + HOUR_NUMBER_HEADER_HEIGHT
        val gridTop = tableTop + headerHeight
        // +1 row of vertical space reserved below the last day for the summary cells.
        val rowHeight = (PAGE_HEIGHT - gridTop - MARGIN) / (daysInMonth + 1)
        val tableBottom = gridTop + rowHeight * daysInMonth
        val summaryRowTop = tableBottom
        val summaryRowBottom = summaryRowTop + rowHeight

        // column headers
        var colX = tableLeft
        val hourGroupLeft = tableLeft + columns.takeWhile { it !is Column.HourlyPain }.sumOf { it.width.toDouble() }.toFloat()
        val hourGroupWidth = columns.count { it is Column.HourlyPain } * HOUR_COL_WIDTH
        val schmerzHeaderLines = listOf("Schmerz", "Dauer + Stärke", "(0=kein – 10=unerträglich)")
        val schmerzLineHeight = 7f
        val schmerzFirstBaseline =
            tableTop + (groupHeaderHeight - schmerzLineHeight * schmerzHeaderLines.size) / 2f + schmerzLineHeight - 1f
        schmerzHeaderLines.forEachIndexed { index, line ->
            canvas.drawText(
                line,
                hourGroupLeft + hourGroupWidth / 2f,
                schmerzFirstBaseline + index * schmerzLineHeight,
                groupLabelPaint,
            )
        }
        for (column in columns) {
            val centerX = colX + column.width / 2f
            if (column.rotatedHeader) {
                canvas.save()
                canvas.translate(centerX + 2f, gridTop - 3f)
                canvas.rotate(-90f)
                canvas.drawText(column.label, 0f, 0f, labelPaint)
                canvas.restore()
            } else if (column is Column.HourlyPain) {
                canvas.drawText(
                    column.label,
                    centerX,
                    tableTop + groupHeaderHeight + HOUR_NUMBER_HEADER_HEIGHT - 2f,
                    labelCenterPaint,
                )
            } else if (column is Column.Medication) {
                val medicationHeaderLines = listOf("Medikamente", "Name – Anzahl – Uhrzeit")
                val medicationLineHeight = 7f
                val medicationFirstBaseline =
                    tableTop + (headerHeight - medicationLineHeight * medicationHeaderLines.size) / 2f + medicationLineHeight - 1f
                medicationHeaderLines.forEachIndexed { index, line ->
                    canvas.drawText(line, centerX, medicationFirstBaseline + index * medicationLineHeight, groupLabelPaint)
                }
            } else {
                canvas.drawText(column.label, centerX, tableTop + headerHeight / 2f + 2f, groupLabelPaint)
            }
            colX += column.width
        }

        // day rows
        for (day in 1..daysInMonth) {
            val rowTop = gridTop + (day - 1) * rowHeight
            val dayPeriods = periodsByDay[day] ?: emptyList()
            colX = tableLeft
            for (column in columns) {
                val value = column.valueFor(day, dayPeriods)
                if (value.isNotEmpty()) {
                    canvas.save()
                    canvas.clipRect(colX, rowTop, colX + column.width, rowTop + rowHeight)
                    if (column is Column.Notes || column is Column.Medication) {
                        canvas.drawText(value, colX + 2f, rowTop + rowHeight - 3f, cellPaint)
                    } else {
                        canvas.drawText(value, colX + column.width / 2f, rowTop + rowHeight - 3f, cellCenterPaint)
                    }
                    canvas.restore()
                }
                colX += column.width
            }
        }

        // summary cells: standalone bordered boxes below the table (not a full row) with
        // the total count of non-empty days, only under the summable columns.
        colX = tableLeft
        for (column in columns) {
            if (column.summable) {
                val count = (1..daysInMonth).count { day ->
                    column.valueFor(day, periodsByDay[day] ?: emptyList()).isNotEmpty()
                }
                canvas.drawLine(colX, summaryRowTop, colX, summaryRowBottom, linePaint)
                canvas.drawLine(colX + column.width, summaryRowTop, colX + column.width, summaryRowBottom, linePaint)
                canvas.drawLine(colX, summaryRowBottom, colX + column.width, summaryRowBottom, linePaint)
                canvas.save()
                canvas.clipRect(colX, summaryRowTop, colX + column.width, summaryRowBottom)
                canvas.drawText(count.toString(), colX + column.width / 2f, summaryRowBottom - 3f, cellCenterPaint)
                canvas.restore()
            }
            colX += column.width
        }

        // vertical grid lines (column boundaries). Boundaries between two hourly-pain
        // columns sit inside the merged "Schmerz Dauer + Stärke" header cell, so they
        // only start below the group header instead of cutting through its label.
        colX = tableLeft
        canvas.drawLine(colX, tableTop, colX, tableBottom, linePaint)
        for (i in columns.indices) {
            colX += columns[i].width
            val isInternalHourBoundary = columns[i] is Column.HourlyPain && columns.getOrNull(i + 1) is Column.HourlyPain
            val lineTop = if (isInternalHourBoundary) tableTop + groupHeaderHeight else tableTop
            canvas.drawLine(colX, lineTop, colX, tableBottom, linePaint)
        }

        // horizontal grid lines: header separators + one per day row. The very first line
        // (table top), the second (header/data boundary) and the last (bottom of the table)
        // are drawn bold to stand out from the regular row lines.
        canvas.drawLine(tableLeft, tableTop, tableLeft + tableWidth, tableTop, boldLinePaint)
        canvas.drawLine(hourGroupLeft, tableTop + groupHeaderHeight, hourGroupLeft + hourGroupWidth, tableTop + groupHeaderHeight, linePaint)
        for (day in 0..daysInMonth) {
            val lineY = gridTop + day * rowHeight
            val paint = if (day == 0 || day == daysInMonth) boldLinePaint else linePaint
            canvas.drawLine(tableLeft, lineY, tableLeft + tableWidth, lineY, paint)
        }
    }
}
