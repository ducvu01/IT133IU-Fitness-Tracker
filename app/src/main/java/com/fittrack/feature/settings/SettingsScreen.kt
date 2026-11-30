package com.fittrack.feature.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.di.AppViewModelProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val reminder by viewModel.reminder.collectAsStateWithLifecycle()

    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }) { padding ->
        // TODO [W3-LONG-02] Replace the placeholder with the real settings UI:
        //   - Row: "Daily reminder" text + Switch(checked = reminder.enabled, onCheckedChange = ...)
        //   - when enabled, a clickable row showing the time ("18:00") that opens a Material3 TimePicker dialog
        //     (rememberTimePickerState + AlertDialog) and calls viewModel.onTimeChanged(hour, minute)
        //   - Android 13+: before enabling the reminder request Manifest.permission.POST_NOTIFICATIONS with
        //     rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission());
        //     if the user denies, keep the switch off and show a Text/Snackbar explaining why.
        Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("TODO: settings (reminder enabled = ${reminder.enabled})")
        }
    }
}
