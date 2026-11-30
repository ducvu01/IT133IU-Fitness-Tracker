package com.fittrack.data.prefs

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** User preference for the daily workout reminder. */
data class ReminderSettings(
    val enabled: Boolean = false,
    val hour: Int = 18,
    val minute: Int = 0
)

/** Jetpack DataStore (Preferences) instance, one per app. */
private val Context.settingsDataStore by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {

    // TODO [W2-LONG-01] Implement this class with Preferences DataStore (context.settingsDataStore)
    //   - define keys: booleanPreferencesKey("reminder_enabled"), intPreferencesKey("reminder_hour"),
    //     intPreferencesKey("reminder_minute")
    //   - reminderSettings: read the keys and map them to ReminderSettings (use the defaults above when missing);
    //     add .catch { } so an IOException emits the default settings instead of crashing
    //   - setReminder(...): persist the 3 values with settingsDataStore.edit { ... }

    val reminderSettings: Flow<ReminderSettings> = flowOf(ReminderSettings())

    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        // TODO [W2-LONG-01] see above
    }
}
