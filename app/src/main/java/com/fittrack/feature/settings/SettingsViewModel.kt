package com.fittrack.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.data.prefs.ReminderSettings
import com.fittrack.data.prefs.SettingsDataStore
import com.fittrack.notification.ReminderScheduler
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsDataStore: SettingsDataStore,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    val reminder: StateFlow<ReminderSettings> = settingsDataStore.reminderSettings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ReminderSettings()
        )

    fun onReminderToggled(enabled: Boolean) {
        viewModelScope.launch {
            val current = reminder.value
            settingsDataStore.setReminder(enabled, current.hour, current.minute)
            if (enabled) {
                reminderScheduler.schedule(current.hour, current.minute)
            } else {
                reminderScheduler.cancel()
            }
        }
    }

    fun onTimeChanged(hour: Int, minute: Int) {
        viewModelScope.launch {
            val current = reminder.value
            settingsDataStore.setReminder(current.enabled, hour, minute)
            if (current.enabled) {
                reminderScheduler.schedule(hour, minute)
            }
        }
    }
}
