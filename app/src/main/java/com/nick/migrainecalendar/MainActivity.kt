package com.nick.migrainecalendar

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
        val periodDao = database.periodDao()
        val profileRepository = ProfileRepository(applicationContext)

        setContent {
            MigraeneKalenderTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Routes.CALENDAR) {
                    composable(Routes.CALENDAR) {
                        CalendarScreen(
                            periodDao = periodDao,
                            onDayClick = { date -> navController.navigate(Routes.headache(date)) },
                            onNavigateToConfig = { navController.navigate(Routes.CONFIG) },
                            onNavigateToExport = { navController.navigate(Routes.EXPORT) },
                        )
                    }
                    composable(Routes.CONFIG) {
                        ConfigurationScreen(
                            profileRepository = profileRepository,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(Routes.EXPORT) {
                        ExportScreen(
                            periodDao = periodDao,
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
                            periodDao = periodDao,
                            onSaved = { navController.popBackStack() },
                            onCancel = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
