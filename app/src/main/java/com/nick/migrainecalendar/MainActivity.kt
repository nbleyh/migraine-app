package com.nick.migrainecalendar

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nick.migrainecalendar.data.AppDatabase
import com.nick.migrainecalendar.data.ProfileRepository
import com.nick.migrainecalendar.ui.CalendarScreen
import com.nick.migrainecalendar.ui.ConfigurationScreen
import com.nick.migrainecalendar.ui.ExportScreen
import com.nick.migrainecalendar.ui.HeadacheScreen
import com.nick.migrainecalendar.ui.theme.MigraeneKalenderTheme
import java.time.LocalDate
import java.util.Locale

private object Routes {
    const val CALENDAR = "calendar"
    const val CONFIG = "config"
    const val EXPORT = "export"
    const val HEADACHE = "headache/{date}"

    fun headache(date: LocalDate) = "headache/$date"
}

class MainActivity : ComponentActivity() {

    // The app's UI is German-only per spec; force the locale so platform composables
    // (e.g. Material3's DatePicker) render German text instead of the device default.
    override fun attachBaseContext(newBase: Context) {
        val config = Configuration(newBase.resources.configuration)
        config.setLocale(Locale.GERMAN)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getInstance(applicationContext)
        val entryDao = database.entryDao()
        val profileRepository = ProfileRepository(applicationContext)

        setContent {
            MigraeneKalenderTheme {
                // First start (profile incomplete) opens the configuration view, later starts
                // the calendar. Nothing is shown during the brief profile load.
                val profileComplete by produceState<Boolean?>(initialValue = null) {
                    value = profileRepository.currentProfile().isComplete
                }
                val startComplete = profileComplete ?: return@MigraeneKalenderTheme
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = if (startComplete) Routes.CALENDAR else Routes.CONFIG,
                ) {
                    composable(Routes.CALENDAR) {
                        CalendarScreen(
                            entryDao = entryDao,
                            onDayClick = { date -> navController.navigate(Routes.headache(date)) },
                            onNavigateToConfig = { navController.navigate(Routes.CONFIG) },
                            onNavigateToExport = { navController.navigate(Routes.EXPORT) },
                        )
                    }
                    composable(Routes.CONFIG) {
                        ConfigurationScreen(
                            profileRepository = profileRepository,
                            isFirstStart = navController.previousBackStackEntry == null,
                            onSaved = {
                                // back to the calendar; on first start it isn't on the stack yet
                                if (!navController.popBackStack(Routes.CALENDAR, inclusive = false)) {
                                    navController.navigate(Routes.CALENDAR) {
                                        popUpTo(Routes.CONFIG) { inclusive = true }
                                    }
                                }
                            },
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(Routes.EXPORT) {
                        ExportScreen(
                            entryDao = entryDao,
                            profileRepository = profileRepository,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(
                        route = Routes.HEADACHE,
                        arguments = listOf(navArgument("date") { type = NavType.StringType }),
                    ) { backStackEntry ->
                        val dateArg = backStackEntry.arguments?.getString("date")
                        val date = LocalDate.parse(dateArg)
                        HeadacheScreen(
                            date = date,
                            entryDao = entryDao,
                            onSaved = { navController.popBackStack() },
                            onCancel = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
