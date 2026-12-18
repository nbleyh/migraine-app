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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nick.migrainecalendar.R
import com.nick.migrainecalendar.data.Activity
import com.nick.migrainecalendar.data.EntryDao
import com.nick.migrainecalendar.data.Medication
import com.nick.migrainecalendar.data.Period
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val titleDateFormatter = DateTimeFormatter.ofPattern("dd. MMMM yyyy", Locale.GERMAN)
private val hourLabels = (1..24).map { "$it:00" }

/** Mutable, Compose-observable holder for one headache period being edited. */
private class PeriodUiState(startHour: Int = 1, endHour: Int = 1, painLevel: Int = 1) {
    var startHour by mutableStateOf(startHour)
    var endHour by mutableStateOf(endHour)
    var painLevel by mutableStateOf(painLevel)

    fun toEntity(date: LocalDate) =
        Period(date = date, startHour = startHour, endHour = endHour, painLevel = painLevel)
}

/** Mutable holder for one medication line being edited. */
private class MedicationUiState(hour: Int? = null, name: String = "") {
    var hour by mutableStateOf(hour)
    var name by mutableStateOf(name)

    val isBlank get() = hour == null && name.isBlank()

    fun toEntity(date: LocalDate) = Medication(date = date, hour = hour, name = name.trim())
}

/** Mutable holder for one activity ("Sonstiges") line being edited. */
private class ActivityUiState(note: String = "") {
    var note by mutableStateOf(note)

    fun toEntity(date: LocalDate) = Activity(date = date, note = note.trim())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeadacheScreen(
    date: LocalDate,
    entryDao: EntryDao,
    onSaved: () -> Unit,
    onCancel: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val periods = remember { mutableStateListOf<PeriodUiState>() }
    val medications = remember { mutableStateListOf<MedicationUiState>() }
    val activities = remember { mutableStateListOf<ActivityUiState>() }

    LaunchedEffect(date) {
        val day = entryDao.getDay(date)
        periods.clear()
        medications.clear()
        activities.clear()
        day.periods.forEach { periods.add(PeriodUiState(it.startHour, it.endHour, it.painLevel)) }
        day.medications.forEach { medications.add(MedicationUiState(it.hour, it.name)) }
        day.activities.forEach { activities.add(ActivityUiState(it.note)) }
    }

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = { TopAppBar(title = { Text(stringResource(R.string.label_ausgewaehltes_datum)) }) },
    ) { padding ->
        // Plain Column instead of LazyColumn: the list is always short, and
        // ExposedDropdownMenuBox crashes when nested inside a lazy layout ancestor
        // (intrinsic measurement isn't supported through SubcomposeLayout).
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                text = date.format(titleDateFormatter),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 12.dp),
            )

            // headache periods
            periods.forEach { period ->
                PeriodCard(
                    period = period,
                    onRemove = { periods.remove(period) },
                    modifier = Modifier.padding(bottom = 16.dp),
                )
            }
            AddButton(R.string.action_add_period) { periods.add(PeriodUiState()) }

            // medications (independent of periods)
            medications.forEach { medication ->
                MedicationCard(
                    medication = medication,
                    onRemove = { medications.remove(medication) },
                    modifier = Modifier.padding(bottom = 16.dp),
                )
            }
            AddButton(R.string.action_add_medication) { medications.add(MedicationUiState()) }

            // activities (independent of periods)
            activities.forEach { activity ->
                ActivityCard(
                    activity = activity,
                    onRemove = { activities.remove(activity) },
                    modifier = Modifier.padding(bottom = 16.dp),
                )
            }
            AddButton(R.string.action_add_activity) { activities.add(ActivityUiState()) }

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
                            entryDao.replaceForDate(
                                date = date,
                                periods = periods.map { it.toEntity(date) },
                                // untouched empty lines are not worth storing
                                medications = medications.filterNot { it.isBlank }.map { it.toEntity(date) },
                                activities = activities.filter { it.note.isNotBlank() }.map { it.toEntity(date) },
                            )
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

@Composable
private fun AddButton(labelRes: Int, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
    ) {
        Icon(Icons.Filled.Add, contentDescription = null)
        Text(text = stringResource(labelRes), modifier = Modifier.padding(start = 8.dp))
    }
}

/** Bordered card with a title and a minus button to remove it. */
@Composable
private fun EntryCard(
    title: String,
    removeDescription: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                Icon(painterResource(R.drawable.ic_remove), contentDescription = removeDescription)
            }
        }
        content()
    }
}

@Composable
private fun PeriodCard(
    period: PeriodUiState,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EntryCard(
        title = stringResource(R.string.label_schmerzdauer_staerke),
        removeDescription = stringResource(R.string.action_remove_period),
        onRemove = onRemove,
        modifier = modifier,
    ) {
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
    }
}

@Composable
private fun MedicationCard(
    medication: MedicationUiState,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EntryCard(
        title = stringResource(R.string.label_medikament),
        removeDescription = stringResource(R.string.action_remove_medication),
        onRemove = onRemove,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            NullableHourDropdown(
                label = stringResource(R.string.label_medikament_uhrzeit),
                value = medication.hour,
                noneLabel = stringResource(R.string.hint_keine_angabe),
                onValueChange = { medication.hour = it },
                modifier = Modifier.weight(1f),
            )
            OutlinedTextField(
                value = medication.name,
                onValueChange = { medication.name = it },
                singleLine = true,
                label = { Text(stringResource(R.string.label_medikament_name)) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ActivityCard(
    activity: ActivityUiState,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EntryCard(
        title = stringResource(R.string.label_aktivitaet),
        removeDescription = stringResource(R.string.action_remove_activity),
        onRemove = onRemove,
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = activity.note,
            onValueChange = { activity.note = it },
            label = { Text(stringResource(R.string.label_sonstiges)) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        )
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
