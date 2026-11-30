package com.fittrack.feature.workout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.data.model.WorkoutType
import com.fittrack.di.AppViewModelProvider
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutEditScreen(
    onNavigateUp: () -> Unit,
    viewModel: WorkoutEditViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // Close the screen as soon as the workout was saved.
    LaunchedEffect(state.saved) {
        if (state.saved) onNavigateUp()
    }

    // TODO [W3-TOAN-01] Error handling: LaunchedEffect(state.errorMessage) -> snackbarHostState.showSnackbar(message)
    //   then viewModel.onErrorShown(). Also disable the Save button while state.isSaving.

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (state.isEditing) "Edit workout" else "Add workout") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        WorkoutForm(
            state = state,
            onTypeChange = viewModel::onTypeChange,
            onDurationChange = viewModel::onDurationChange,
            onCaloriesChange = viewModel::onCaloriesChange,
            onDateChange = viewModel::onDateChange,
            onNotesChange = viewModel::onNotesChange,
            onSave = viewModel::onSave,
            modifier = Modifier.padding(padding)
        )
    }
}

/** Stateless form layout. */
@Composable
fun WorkoutForm(
    state: WorkoutEditUiState,
    onTypeChange: (WorkoutType) -> Unit,
    onDurationChange: (String) -> Unit,
    onCaloriesChange: (String) -> Unit,
    onDateChange: (LocalDate) -> Unit,
    onNotesChange: (String) -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO [W1-TOAN-03] Build the form (verticalScroll Column, 16.dp padding):
    //   - workout type: ExposedDropdownMenuBox listing WorkoutType.entries (show type.label)
    //   - duration OutlinedTextField (KeyboardType.Number, isError + supportingText = state.validation.durationError)
    //   - calories OutlinedTextField (number keyboard, label "Calories (optional)", supportingText = caloriesError or
    //     "Leave empty to estimate automatically")
    //   - notes OutlinedTextField (multi-line, optional)
    //   - Save Button -> onSave
    // TODO [W2-TOAN-03] Date field: a read-only OutlinedTextField showing state.date; clicking opens a Material3
    //   DatePickerDialog (rememberDatePickerState); convert the picked millis to LocalDate (UTC) and call onDateChange.
    //   Show state.validation.dateError.
    // TODO [W3-TOAN-02] Landscape: put the fields in two columns (Row with two Columns, weight(1f)) when
    //   LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE.
    Column(modifier.padding(16.dp)) {
        Text("TODO: workout form")
        Button(onClick = onSave) { Text("Save") }
    }
}
