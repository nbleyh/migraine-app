package com.nick.migrainecalendar.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDate

private val Context.profileDataStore by preferencesDataStore(name = "profile")

data class Profile(
    val vorname: String = "",
    val nachname: String = "",
    val geburtsdatum: LocalDate? = null,
) {
    /** All configuration fields are mandatory. */
    val isComplete get() = vorname.isNotBlank() && nachname.isNotBlank() && geburtsdatum != null
}

class ProfileRepository(private val context: Context) {
    private val keyVorname = stringPreferencesKey("vorname")
    private val keyNachname = stringPreferencesKey("nachname")
    private val keyGeburtsdatum = stringPreferencesKey("geburtsdatum")

    val profileFlow: Flow<Profile> = context.profileDataStore.data.map { prefs ->
        Profile(
            vorname = prefs[keyVorname] ?: "",
            nachname = prefs[keyNachname] ?: "",
            geburtsdatum = prefs[keyGeburtsdatum]?.let { runCatching { LocalDate.parse(it) }.getOrNull() },
        )
    }

    suspend fun currentProfile(): Profile = profileFlow.first()

    suspend fun save(profile: Profile) {
        context.profileDataStore.edit { prefs ->
            prefs[keyVorname] = profile.vorname
            prefs[keyNachname] = profile.nachname
            if (profile.geburtsdatum != null) {
                prefs[keyGeburtsdatum] = profile.geburtsdatum.toString()
            }
        }
    }
}
