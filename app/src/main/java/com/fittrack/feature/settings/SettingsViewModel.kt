package com.fittrack.feature.settings

import androidx.lifecycle.ViewModel
import com.fittrack.data.prefs.ReminderSettings
import com.fittrack.data.prefs.SettingsDataStore
import com.fittrack.notification.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(
    private val settingsDataStore: SettingsDataStore,
    private val reminderScheduler: ReminderScheduler
) : ViewModel() {

    // TODO [W3-LONG-01] reminder: expose settingsDataStore.reminderSettings as a StateFlow
    //   (.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ReminderSettings()))
    private val _reminder = MutableStateFlow(ReminderSettings())
    val reminder: StateFlow<ReminderSettings> = _reminder.asStateFlow()

    // TODO [W3-LONG-01] onReminderToggled(enabled): save with settingsDataStore.setReminder(...) in viewModelScope.launch;
    //   if enabled -> reminderScheduler.schedule(hour, minute) else reminderScheduler.cancel()
    fun onReminderToggled(enabled: Boolean) {
    }

    // TODO [W3-LONG-01] onTimeChanged(hour, minute): save it; if the reminder is enabled re-schedule it
    fun onTimeChanged(hour: Int, minute: Int) {
    }
}
