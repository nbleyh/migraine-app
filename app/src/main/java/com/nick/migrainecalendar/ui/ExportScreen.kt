package com.nick.migrainecalendar.ui

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.nick.migrainecalendar.R
import com.nick.migrainecalendar.data.PeriodDao
import com.nick.migrainecalendar.data.ProfileRepository
import com.nick.migrainecalendar.pdf.PdfExporter
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExportScreen(
    periodDao: PeriodDao,
    profileRepository: ProfileRepository,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var startMonth by remember { mutableStateOf(YearMonth.now()) }
    var endMonth by remember { mutableStateOf(YearMonth.now()) }

    val noEntriesMessage = stringResource(R.string.export_no_entries)
    val successMessage = stringResource(R.string.export_success)
    val errorMessage = stringResource(R.string.export_error)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.export_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = null)
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(stringResource(R.string.export_description))
            Text(stringResource(R.string.export_start_month), style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { startMonth = startMonth.minusMonths(1) }) {
                    Icon(
                        Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.calendar_previous_month),
                    )
                }
                val startMonthName = startMonth.month.getDisplayName(TextStyle.FULL, Locale.GERMAN)
                Text(
                    text = "$startMonthName ${startMonth.year}",
                    style = MaterialTheme.typography.titleLarge,
                )
                IconButton(onClick = { startMonth = startMonth.plusMonths(1) }) {
                    Icon(
                        Icons.Filled.ArrowForward,
                        contentDescription = stringResource(R.string.calendar_next_month),
                    )
                }
            }
            Text(stringResource(R.string.export_end_month), style = MaterialTheme.typography.labelLarge)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { endMonth = endMonth.minusMonths(1) }) {
                    Icon(
                        Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.calendar_previous_month),
                    )
                }
                val endMonthName = endMonth.month.getDisplayName(TextStyle.FULL, Locale.GERMAN)
                Text(
                    text = "$endMonthName ${endMonth.year}",
                    style = MaterialTheme.typography.titleLarge,
                )
                IconButton(onClick = { endMonth = endMonth.plusMonths(1) }) {
                    Icon(
                        Icons.Filled.ArrowForward,
                        contentDescription = stringResource(R.string.calendar_next_month),
                    )
                }
            }
            Button(
                onClick = {
                    scope.launch {
                        val rangeStart = if (endMonth < startMonth) endMonth else startMonth
                        val rangeEnd = if (endMonth < startMonth) startMonth else endMonth
                        val periods = periodDao.getBetween(rangeStart.atDay(1), rangeEnd.atEndOfMonth())
                        if (periods.isEmpty()) {
                            statusMessage = noEntriesMessage
                            return@launch
                        }
                        val profile = profileRepository.currentProfile()
                        try {
                            val document = PdfExporter.export(profile, periods)
                            val exportsDir = File(context.getExternalFilesDir(null), "exports").apply { mkdirs() }
                            val file = File(exportsDir, "migraene_export_${rangeStart}_${rangeEnd}.pdf")
                            FileOutputStream(file).use { document.writeTo(it) }
                            document.close()

                            val uri = FileProvider.getUriForFile(
                                context,
                                "com.nick.migrainecalendar.fileprovider",
                                file,
                            )
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                setDataAndType(uri, "application/pdf")
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                            statusMessage = successMessage
                            runCatching { context.startActivity(intent) }
                        } catch (e: Exception) {
                            statusMessage = errorMessage
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.export_button))
            }
            statusMessage?.let { Text(it, modifier = Modifier.padding(top = 8.dp)) }
        }
    }
}
