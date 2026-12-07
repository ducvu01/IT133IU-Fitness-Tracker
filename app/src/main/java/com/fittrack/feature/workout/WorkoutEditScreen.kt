package com.fittrack.feature.workout

import android.content.res.Configuration
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.data.model.WorkoutType
import com.fittrack.di.AppViewModelProvider
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

private val DATE_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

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

    // Show save/load errors in a Snackbar, then tell the ViewModel the message was shown.
    val errorMessage = state.errorMessage
    LaunchedEffect(errorMessage) {
        if (errorMessage != null) {
            snackbarHostState.showSnackbar(errorMessage)
            viewModel.onErrorShown()
        }
    }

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

/** Stateless form layout: one column in portrait, two columns in landscape. */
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
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val fieldSpacing = Arrangement.spacedBy(12.dp)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = fieldSpacing
    ) {
        if (isLandscape) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Column(Modifier.weight(1f), verticalArrangement = fieldSpacing) {
                    WorkoutTypeDropdown(state.type, onTypeChange)
                    DurationField(state.duration, state.validation.durationError, onDurationChange)
                    DateField(state.date, state.validation.dateError, onDateChange)
                }
                Column(Modifier.weight(1f), verticalArrangement = fieldSpacing) {
                    CaloriesField(state.calories, state.validation.caloriesError, onCaloriesChange)
                    NotesField(state.notes, onNotesChange)
                }
            }
        } else {
            WorkoutTypeDropdown(state.type, onTypeChange)
            DurationField(state.duration, state.validation.durationError, onDurationChange)
            CaloriesField(state.calories, state.validation.caloriesError, onCaloriesChange)
            DateField(state.date, state.validation.dateError, onDateChange)
            NotesField(state.notes, onNotesChange)
        }

        Button(
            onClick = onSave,
            enabled = !state.isSaving,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.isSaving) "Saving..." else "Save")
        }
    }
}

/** Dropdown listing every [WorkoutType]. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WorkoutTypeDropdown(
    selected: WorkoutType,
    onTypeChange: (WorkoutType) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selected.label,
            onValueChange = {},
            readOnly = true,
            label = { Text("Workout type") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            WorkoutType.entries.forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.label) },
                    onClick = {
                        onTypeChange(type)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun DurationField(value: String, error: String?, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Duration (minutes)") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = error != null,
        supportingText = { if (error != null) Text(error) },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun CaloriesField(value: String, error: String?, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Calories (optional)") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = error != null,
        supportingText = { Text(error ?: "Leave empty to estimate automatically") },
        modifier = Modifier.fillMaxWidth()
    )
}

/** Read-only date field; tapping it (or the calendar icon) opens a Material 3 date picker. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DateField(date: LocalDate, error: String?, onDateChange: (LocalDate) -> Unit) {
    var showPicker by rememberSaveable { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    LaunchedEffect(isPressed) {
        if (isPressed) showPicker = true
    }

    OutlinedTextField(
        value = date.format(DATE_FORMAT),
        onValueChange = {},
        readOnly = true,
        label = { Text("Date") },
        trailingIcon = {
            IconButton(onClick = { showPicker = true }) {
                Icon(Icons.Filled.DateRange, contentDescription = "Choose date")
            }
        },
        isError = error != null,
        supportingText = { if (error != null) Text(error) },
        interactionSource = interactionSource,
        modifier = Modifier.fillMaxWidth()
    )

    if (showPicker) {
        val pickerState = rememberDatePickerState(
            initialSelectedDateMillis = date.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        )
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let { millis ->
                            onDateChange(Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate())
                        }
                        showPicker = false
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }
}

@Composable
private fun NotesField(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Notes (optional)") },
        minLines = 3,
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
private fun WorkoutFormPreview() {
    WorkoutForm(
        state = WorkoutEditUiState(
            duration = "0",
            validation = ValidationResult(durationError = "Duration must be 1-600 minutes")
        ),
        onTypeChange = {},
        onDurationChange = {},
        onCaloriesChange = {},
        onDateChange = {},
        onNotesChange = {},
        onSave = {}
    )
}

@Preview(showBackground = true, widthDp = 800, heightDp = 400)
@Composable
private fun WorkoutFormLandscapePreview() {
    WorkoutForm(
        state = WorkoutEditUiState(duration = "30", notes = "Morning run"),
        onTypeChange = {},
        onDurationChange = {},
        onCaloriesChange = {},
        onDateChange = {},
        onNotesChange = {},
        onSave = {}
    )
}
