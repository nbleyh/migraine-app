package com.nick.migrainecalendar.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nick.migrainecalendar.R
import com.nick.migrainecalendar.data.Period
import com.nick.migrainecalendar.data.PeriodDao
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val titleDateFormatter = DateTimeFormatter.ofPattern("dd. MMMM yyyy", Locale.GERMAN)
private val hourLabels = (1..24).map { "$it:00" }

/** Mutable, Compose-observable holder for one period being edited. */
private class PeriodUiState(
    startHour: Int = 1,
    endHour: Int = 1,
    painLevel: Int = 1,
    notes: String = "",
    medicationTime: Int? = null,
    medicationName: String = "",
) {
    var startHour by mutableStateOf(startHour)
    var endHour by mutableStateOf(endHour)
    var painLevel by mutableStateOf(painLevel)
    var notes by mutableStateOf(notes)
    var medicationTime by mutableStateOf(medicationTime)
    var medicationName by mutableStateOf(medicationName)

    fun toPeriod(date: LocalDate) = Period(
        date = date,
        startHour = startHour,
        endHour = endHour,
        painLevel = painLevel,
        notes = notes,
        medicationTime = medicationTime,
        medicationName = medicationName.ifBlank { null },
    )
}

private sealed class ListItem {
    object Title : ListItem()
    data class PeriodItem(val period: PeriodUiState) : ListItem()
    object AddButton : ListItem()
    object Actions : ListItem()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeadacheScreen(
    date: LocalDate,
    periodDao: PeriodDao,
    onSaved: () -> Unit,
    onCancel: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val periods = remember { mutableStateListOf<PeriodUiState>() }

    LaunchedEffect(date) {
        val existing = periodDao.getByDate(date)
        periods.clear()
        existing.forEach {
            periods.add(
                PeriodUiState(
                    startHour = it.startHour,
                    endHour = it.endHour,
                    painLevel = it.painLevel,
                    notes = it.notes,
                    medicationTime = it.medicationTime,
                    medicationName = it.medicationName ?: "",
                ),
            )
        }
    }

    val items = buildList {
        add(ListItem.Title)
        periods.forEach { add(ListItem.PeriodItem(it)) }
        add(ListItem.AddButton)
        add(ListItem.Actions)
    }

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = { TopAppBar(title = { Text(stringResource(R.string.label_ausgewaehltes_datum)) }) },
    ) { padding ->
        // Plain Column instead of LazyColumn: this list is always short (a handful of
        // period cards), and ExposedDropdownMenuBox crashes when nested inside a lazy
        // layout ancestor (intrinsic measurement isn't supported through SubcomposeLayout).
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            items.forEach { item ->
                when (item) {
                    is ListItem.Title -> {
                        Text(
                            text = date.format(titleDateFormatter),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(vertical = 12.dp),
                        )
                    }
                    is ListItem.PeriodItem -> {
                        PeriodCard(
                            period = item.period,
                            onRemove = { periods.remove(item.period) },
                            modifier = Modifier.padding(bottom = 16.dp),
                        )
                    }
                    is ListItem.AddButton -> {
                        OutlinedButton(
                            onClick = { periods.add(PeriodUiState()) },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null)
                            Text(
                                text = stringResource(R.string.action_add_period),
                                modifier = Modifier.padding(start = 8.dp),
                            )
                        }
                    }
                    is ListItem.Actions -> {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                                Text(stringResource(R.string.action_cancel))
                            }
                            Button(
                                onClick = {
                                    scope.launch {
                                        periodDao.replaceForDate(date, periods.map { it.toPeriod(date) })
                                        onSaved()
                                    }
                                },
                                modifier = Modifier.weight(1f),
                            ) {
                                Text(stringResource(R.string.action_save))
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PeriodCard(
    period: PeriodUiState,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.label_schmerzdauer_staerke),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.action_remove_period))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            HourDropdown(
                label = stringResource(R.string.label_von),
                value = period.startHour,
                onValueChange = { hour ->
                    period.startHour = hour
                    if (period.endHour < hour) period.endHour = hour
                },
                modifier = Modifier.weight(1f),
            )
            HourDropdown(
                label = stringResource(R.string.label_bis),
                value = period.endHour,
                onValueChange = { hour -> period.endHour = hour },
                modifier = Modifier.weight(1f),
            )
            PainDropdown(
                label = stringResource(R.string.label_staerke),
                value = period.painLevel,
                onValueChange = { period.painLevel = it },
                modifier = Modifier.weight(1f),
            )
        }
        Text(
            text = stringResource(R.string.label_sonstiges),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp),
        )
        OutlinedTextField(
            value = period.notes,
            onValueChange = { period.notes = it },
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        )
        val keineAngabe = stringResource(R.string.hint_keine_angabe)
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            NullableHourDropdown(
                label = stringResource(R.string.label_medikament_uhrzeit),
                value = period.medicationTime,
                noneLabel = keineAngabe,
                onValueChange = { period.medicationTime = it },
                modifier = Modifier.weight(1f),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.label_medikament_name),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedTextField(
                    value = period.medicationName,
                    onValueChange = { period.medicationName = it },
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HourDropdown(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }, modifier = modifier) {
        OutlinedTextField(
            value = hourLabels[value - 1],
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            (1..24).forEach { hour ->
                DropdownMenuItem(
                    text = { Text(hourLabels[hour - 1]) },
                    onClick = { onValueChange(hour); expanded = false },
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NullableHourDropdown(
    label: String,
    value: Int?,
    noneLabel: String,
    onValueChange: (Int?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }, modifier = modifier) {
        OutlinedTextField(
            value = value?.let { hourLabels[it - 1] } ?: noneLabel,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text(noneLabel) }, onClick = { onValueChange(null); expanded = false })
            (1..24).forEach { hour ->
                DropdownMenuItem(
                    text = { Text(hourLabels[hour - 1]) },
                    onClick = { onValueChange(hour); expanded = false },
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PainDropdown(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }, modifier = modifier) {
        OutlinedTextField(
            value = value.toString(),
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            (1..10).forEach { level ->
                DropdownMenuItem(
                    text = { Text(level.toString()) },
                    onClick = { onValueChange(level); expanded = false },
                )
            }
        }
    }
}
