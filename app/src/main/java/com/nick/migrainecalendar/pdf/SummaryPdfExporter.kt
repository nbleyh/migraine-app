package com.nick.migrainecalendar.pdf

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.nick.migrainecalendar.data.DayEntries
import com.nick.migrainecalendar.data.Profile
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

/**
 * Summary export: landscape pages listing one row per month, matching the paper form
 * "Auflistung der Häufigkeit von Kopfschmerzen und der regelmäßig eingenommenen
 * Kopfschmerzmedikamente".
 *
 * Column mapping (1-based, as in the spec):
 *  1 Monat
 *  2 Anzahl der Migräneattacken     = days with at least one headache period
 *  3 Tage mit KS – Migräne          = same as column 2
 *  4 Tage mit KS – Spannungs-KS     = empty
 *  5 Tabletten – Triptane           = number of medication entries
 *  6 Tabletten – Sonstiges          = empty
 *  7 Einnahmetage                   = days with at least one medication entry
 *  8 Dauermedikation für KS         = empty
 *  9 Bemerkungen                    = empty
 */
object SummaryPdfExporter {

    private const val PAGE_WIDTH = 842
    private const val PAGE_HEIGHT = 595
    private const val MARGIN = 24f
    private const val GROUP_HEADER_HEIGHT = 44f
    private const val SUB_HEADER_HEIGHT = 56f
    private const val ROW_HEIGHT = 26f
    private const val ROWS_PER_PAGE = 12
    private const val HEADER_LINE_HEIGHT = 9.5f

    private val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    private class SummaryColumn(
        val header: String,
        val width: Float,
        /** Label of the group header spanning this and neighbouring columns, if any. */
        val group: String? = null,
        val value: (MonthStats) -> String = { "" },
    )

    private data class MonthStats(
        val month: YearMonth,
        val headacheDays: Int,
        val medicationCount: Int,
        val medicationDays: Int,
    )

    private val columns = listOf(
        SummaryColumn("Monat", 100f, value = { monthLabel(it.month) }),
        SummaryColumn("Anzahl der Migräneattacken im Monat", 70f, value = { it.headacheDays.toString() }),
        SummaryColumn(
            "Migräne", 65f,
            group = "Anzahl der Tage mit Kopfschmerzen pro Monat",
            value = { it.headacheDays.toString() },
        ),
        SummaryColumn("Spannungs-KS", 75f, group = "Anzahl der Tage mit Kopfschmerzen pro Monat"),
        SummaryColumn(
            "Triptane", 70f,
            group = "Anzahl der eingenommenen Tabletten im Monat",
            value = { it.medicationCount.toString() },
        ),
        SummaryColumn("Sonstiges", 70f, group = "Anzahl der eingenommenen Tabletten im Monat"),
        SummaryColumn(
            "Anzahl der Einnahmetage von (akut) Schmerztabletten (auch Triptane) pro Monat\n" +
                "max. 10 pro Monat\n24 h = 1 Medikamenteneinnahmetag",
            120f,
            value = { it.medicationDays.toString() },
        ),
        SummaryColumn("Dauermedikation für KS", 105f),
        SummaryColumn("Bemerkungen", 119f),
    )

    private fun monthLabel(month: YearMonth) =
        "${month.month.getDisplayName(TextStyle.FULL, Locale.GERMAN)} ${month.year}"

    /** One row for every month from [startMonth] to [endMonth], including months without entries. */
    fun export(
        profile: Profile,
        startMonth: YearMonth,
        endMonth: YearMonth,
        entries: Map<LocalDate, DayEntries>,
    ): PdfDocument {
        val months = generateSequence(startMonth) { it.plusMonths(1) }
            .takeWhile { it <= endMonth }
            .toList()
        val stats = months.map { month ->
            val monthEntries = entries.filterKeys { YearMonth.from(it) == month }.values
            MonthStats(
                month = month,
                headacheDays = monthEntries.count { it.periods.isNotEmpty() },
                medicationCount = monthEntries.sumOf { it.medications.size },
                medicationDays = monthEntries.count { it.medications.isNotEmpty() },
            )
        }

        val document = PdfDocument()
        stats.chunked(ROWS_PER_PAGE).forEachIndexed { index, pageStats ->
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, index + 1).create()
            val page = document.startPage(pageInfo)
            drawPage(page.canvas, profile, startMonth, endMonth, pageStats)
            document.finishPage(page)
        }
        return document
    }

    private fun drawPage(
        canvas: Canvas,
        profile: Profile,
        startMonth: YearMonth,
        endMonth: YearMonth,
        rows: List<MonthStats>,
    ) {
        val titlePaint = Paint().apply { textSize = 13f; isAntiAlias = true; isFakeBoldText = true }
        val textPaint = Paint().apply { textSize = 11f; isAntiAlias = true }
        val headerPaint = Paint().apply {
            textSize = 8f; isAntiAlias = true; isFakeBoldText = true; textAlign = Paint.Align.CENTER
        }
        val cellPaint = Paint().apply { textSize = 10f; isAntiAlias = true; textAlign = Paint.Align.CENTER }
        val linePaint = Paint().apply { strokeWidth = 0.8f; color = Color.BLACK }

        // page header: title, name + birthdate, months covered
        var y = MARGIN + 12f
        canvas.drawText("Auflistung der Häufigkeit von Kopfschmerzen und der", MARGIN, y, titlePaint)
        y += 16f
        canvas.drawText("regelmäßig eingenommenen Kopfschmerzmedikamente", MARGIN, y, titlePaint)
        y += 24f
        val birthDate = profile.geburtsdatum?.format(dateFormatter) ?: ""
        canvas.drawText("${profile.vorname} ${profile.nachname}, geb. am $birthDate".trim(), MARGIN, y, textPaint)
        y += 15f
        val range = if (startMonth == endMonth) monthLabel(startMonth)
        else "${monthLabel(startMonth)} – ${monthLabel(endMonth)}"
        canvas.drawText("Zeitraum: $range", MARGIN, y, textPaint)
        y += 14f

        val tableLeft = MARGIN
        val tableTop = y
        val tableWidth = columns.sumOf { it.width.toDouble() }.toFloat()
        val headerBottom = tableTop + GROUP_HEADER_HEIGHT + SUB_HEADER_HEIGHT
        val tableBottom = headerBottom + ROWS_PER_PAGE * ROW_HEIGHT

        // column headers. Grouped columns get the group label on top and their own label
        // below; ungrouped columns span the full header height.
        var x = tableLeft
        var i = 0
        while (i < columns.size) {
            val column = columns[i]
            if (column.group == null) {
                drawWrappedCentered(
                    canvas, column.header, x, tableTop, column.width,
                    GROUP_HEADER_HEIGHT + SUB_HEADER_HEIGHT, headerPaint,
                )
                canvas.drawLine(x, tableTop, x, tableBottom, linePaint)
                x += column.width
                i++
            } else {
                val groupColumns = columns.drop(i).takeWhile { it.group == column.group }
                val groupWidth = groupColumns.sumOf { it.width.toDouble() }.toFloat()
                drawWrappedCentered(canvas, column.group, x, tableTop, groupWidth, GROUP_HEADER_HEIGHT, headerPaint)
                canvas.drawLine(x, tableTop + GROUP_HEADER_HEIGHT, x + groupWidth, tableTop + GROUP_HEADER_HEIGHT, linePaint)
                canvas.drawLine(x, tableTop, x, tableBottom, linePaint)
                var subX = x
                groupColumns.forEachIndexed { subIndex, sub ->
                    drawWrappedCentered(
                        canvas, sub.header, subX, tableTop + GROUP_HEADER_HEIGHT,
                        sub.width, SUB_HEADER_HEIGHT, headerPaint,
                    )
                    if (subIndex > 0) canvas.drawLine(subX, tableTop + GROUP_HEADER_HEIGHT, subX, tableBottom, linePaint)
                    subX += sub.width
                }
                x += groupWidth
                i += groupColumns.size
            }
        }
        canvas.drawLine(tableLeft + tableWidth, tableTop, tableLeft + tableWidth, tableBottom, linePaint)

        // horizontal lines: top, header bottom, every row
        canvas.drawLine(tableLeft, tableTop, tableLeft + tableWidth, tableTop, linePaint)
        for (row in 0..ROWS_PER_PAGE) {
            val lineY = headerBottom + row * ROW_HEIGHT
            canvas.drawLine(tableLeft, lineY, tableLeft + tableWidth, lineY, linePaint)
        }

        // month rows (remaining rows stay empty, as on the paper form)
        rows.forEachIndexed { rowIndex, stats ->
            val baseline = headerBottom + rowIndex * ROW_HEIGHT + ROW_HEIGHT / 2f + 3.5f
            var colX = tableLeft
            for (column in columns) {
                val value = column.value(stats)
                if (value.isNotEmpty()) canvas.drawText(value, colX + column.width / 2f, baseline, cellPaint)
                colX += column.width
            }
        }
    }

    /** Word-wraps [text] (explicit '\n' honoured) and draws it centered in the given box. */
    private fun drawWrappedCentered(
        canvas: Canvas,
        text: String,
        left: Float,
        top: Float,
        width: Float,
        height: Float,
        paint: Paint,
    ) {
        val maxWidth = width - 6f
        val lines = text.split('\n').flatMap { paragraph ->
            val wrapped = mutableListOf<String>()
            var current = ""
            for (word in paragraph.split(' ')) {
                val candidate = if (current.isEmpty()) word else "$current $word"
                if (paint.measureText(candidate) <= maxWidth || current.isEmpty()) {
                    current = candidate
                } else {
                    wrapped += current
                    current = word
                }
            }
            if (current.isNotEmpty()) wrapped += current
            wrapped
        }
        val firstBaseline = top + (height - lines.size * HEADER_LINE_HEIGHT) / 2f + HEADER_LINE_HEIGHT - 2f
        lines.forEachIndexed { index, line ->
            canvas.drawText(line, left + width / 2f, firstBaseline + index * HEADER_LINE_HEIGHT, paint)
        }
    }
}
