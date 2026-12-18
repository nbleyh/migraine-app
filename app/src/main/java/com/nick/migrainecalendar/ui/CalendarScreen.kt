package com.nick.migrainecalendar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.ui.res.painterResource
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nick.migrainecalendar.R
import com.nick.migrainecalendar.data.EntryDao
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

private val weekdayLabels = listOf("Mo", "Di", "Mi", "Do", "Fr", "Sa", "So")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    entryDao: EntryDao,
    onDayClick: (LocalDate) -> Unit,
    onNavigateToConfig: () -> Unit,
    onNavigateToExport: () -> Unit,
) {
    // rememberSaveable: keep the shown month when coming back from the headache view.
    var yearMonth by rememberSaveable { mutableStateOf(YearMonth.now()) }
    var datesWithPeriods by remember { mutableStateOf(setOf<LocalDate>()) }
    var datesWithMedication by remember { mutableStateOf(setOf<LocalDate>()) }

    LaunchedEffect(yearMonth) {
        val start = yearMonth.atDay(1)
        val end = yearMonth.atEndOfMonth()
        datesWithPeriods = entryDao.getPeriodDatesInRange(start, end).toSet()
        datesWithMedication = entryDao.getMedicationDatesInRange(start, end).toSet()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nav_calendar)) },
                actions = {
                    IconButton(onClick = onNavigateToConfig) {
                        Icon(Icons.Filled.Settings, contentDescription = stringResource(R.string.nav_config))
                    }
                    IconButton(onClick = onNavigateToExport) {
                        Icon(painter = painterResource(R.drawable.ic_file), contentDescription = stringResource(R.string.export_title))
                    }
                },
            )
        },
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { yearMonth = yearMonth.minusMonths(1) }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = null)
                }
                val monthName = yearMonth.month.getDisplayName(TextStyle.FULL, Locale.GERMAN)
                Text(
                    text = "$monthName ${yearMonth.year}",
                    style = MaterialTheme.typography.titleLarge,
                )
                IconButton(onClick = { yearMonth = yearMonth.plusMonths(1) }) {
                    Icon(Icons.Filled.ArrowForward, contentDescription = null)
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                weekdayLabels.forEach { label ->
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Text(text = label, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }

            val firstOfMonth = yearMonth.atDay(1)
            val leadingBlanks = firstOfMonth.dayOfWeek.value - DayOfWeek.MONDAY.value
            val daysInMonth = yearMonth.lengthOfMonth()
            val totalCells = leadingBlanks + daysInMonth
            val rows = (totalCells + 6) / 7

            for (row in 0 until rows) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (col in 0 until 7) {
                        val cellIndex = row * 7 + col
                        val dayNumber = cellIndex - leadingBlanks + 1
                        Box(
                            modifier = Modifier.weight(1f).aspectRatio(1f).padding(2.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (dayNumber in 1..daysInMonth) {
                                val date = yearMonth.atDay(dayNumber)
                                val circleColor = dayCircleColor(
                                    hasHeadache = date in datesWithPeriods,
                                    hasMedication = date in datesWithMedication,
                                )
                                val isToday = date == LocalDate.now()
                                Box(
                                    modifier = Modifier
                                        .aspectRatio(1f)
                                        .padding(2.dp)
                                        .let {
                                            if (circleColor != null) it.border(2.dp, circleColor, CircleShape) else it
                                        }
                                        .let {
                                            if (isToday) {
                                                it.background(
                                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                                                    CircleShape,
                                                )
                                            } else it
                                        }
                                        .clickable { onDayClick(date) },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(text = dayNumber.toString())
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private val HeadacheRed = Color(0xFFE53935)
private val MedicationYellow = Color(0xFFFFC400)
private val HeadacheAndMedicationOrange = Color(0xFFFF8C00)

/** Red = headache, yellow = medication, orange = both; null = no circle. */
private fun dayCircleColor(hasHeadache: Boolean, hasMedication: Boolean): Color? = when {
    hasHeadache && hasMedication -> HeadacheAndMedicationOrange
    hasHeadache -> HeadacheRed
    hasMedication -> MedicationYellow
    else -> null
}
