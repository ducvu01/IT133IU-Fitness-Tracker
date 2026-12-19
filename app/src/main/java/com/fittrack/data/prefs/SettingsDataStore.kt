package com.fittrack.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

/** User preference for the daily workout reminder. */
data class ReminderSettings(
    val enabled: Boolean = false,
    val hour: Int = 18,
    val minute: Int = 0
)

/** Jetpack DataStore (Preferences) instance, one per app. */
private val Context.settingsDataStore by preferencesDataStore(name = "settings")

/** Reads and writes the reminder settings with Preferences DataStore. */
class SettingsDataStore(private val context: Context) {

    private object PreferencesKeys {
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
    }

    /** The saved reminder settings; falls back to the defaults when nothing was saved or the file cannot be read. */
    val reminderSettings: Flow<ReminderSettings> = context.settingsDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            ReminderSettings(
                enabled = preferences[PreferencesKeys.REMINDER_ENABLED] ?: false,
                hour = preferences[PreferencesKeys.REMINDER_HOUR] ?: 18,
                minute = preferences[PreferencesKeys.REMINDER_MINUTE] ?: 0
            )
        }

    /** Persists the reminder switch and the chosen time ([hour] 0-23, [minute] 0-59). */
    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        context.settingsDataStore.edit { preferences ->
            preferences[PreferencesKeys.REMINDER_ENABLED] = enabled
            preferences[PreferencesKeys.REMINDER_HOUR] = hour
            preferences[PreferencesKeys.REMINDER_MINUTE] = minute
        }
    }
}
