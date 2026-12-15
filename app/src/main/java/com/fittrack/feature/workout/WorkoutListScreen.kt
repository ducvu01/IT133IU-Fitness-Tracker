package com.fittrack.feature.workout

import android.content.res.Configuration
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.di.AppViewModelProvider
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutListScreen(
    onAddClick: () -> Unit,
    onEditClick: (Long) -> Unit,
    viewModel: WorkoutListViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // Show a failed delete (or any other list error) once, then tell the ViewModel it was shown.
    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.onErrorShown()
        }
    }

    // Id of the workout waiting for delete confirmation (null = no dialog). Saved by id so the
    // dialog survives a screen rotation; it closes by itself if that workout is no longer listed.
    var workoutToDeleteId by rememberSaveable { mutableStateOf<Long?>(null) }
    val workoutToDelete = state.workouts.find { it.id == workoutToDeleteId }
    if (workoutToDelete != null) {
        DeleteWorkoutDialog(
            workout = workoutToDelete,
            onConfirm = {
                viewModel.deleteWorkout(workoutToDelete)
                workoutToDeleteId = null
            },
            onDismiss = { workoutToDeleteId = null }
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Workouts") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Filled.Add, contentDescription = "Add workout")
            }
        }
    ) { padding ->
        WorkoutListContent(
            state = state,
            onQueryChange = viewModel::onQueryChange,
            onTypeSelected = viewModel::onTypeSelected,
            onWorkoutClick = onEditClick,
            onDeleteClick = { workout -> workoutToDeleteId = workout.id },
            modifier = Modifier.padding(padding)
        )
    }
}

/** Stateless list layout: search bar + filter chips + list (or empty state). */
@Composable
fun WorkoutListContent(
    state: WorkoutListUiState,
    onQueryChange: (String) -> Unit,
    onTypeSelected: (WorkoutType?) -> Unit,
    onWorkoutClick: (Long) -> Unit,
    onDeleteClick: (Workout) -> Unit,
    modifier: Modifier = Modifier
) {
    // Landscape has room for two cards side by side.
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    Column(modifier.fillMaxSize()) {
        SearchAndFilterBar(
            query = state.query,
            selectedType = state.selectedType,
            onQueryChange = onQueryChange,
            onTypeSelected = onTypeSelected
        )

        when {
            // First load from the database has not finished yet
            state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

            // Nothing to show: friendly empty state instead of a blank screen
            state.workouts.isEmpty() -> Box(
                Modifier.fillMaxSize().padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                val isFiltering = state.query.isNotBlank() || state.selectedType != null
                Text(
                    text = if (isFiltering) "No workouts match your search" else "No workouts yet - tap + to add one",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            else -> {
                val listPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp) // room for the FAB
                val spacing = Arrangement.spacedBy(8.dp)
                if (isLandscape) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = listPadding,
                        verticalArrangement = spacing,
                        horizontalArrangement = spacing
                    ) {
                        gridItems(state.workouts, key = { it.id }) { workout ->
                            WorkoutItem(
                                workout = workout,
                                onClick = { onWorkoutClick(workout.id) },
                                onDelete = { onDeleteClick(workout) }
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = listPadding,
                        verticalArrangement = spacing
                    ) {
                        // key = id lets Compose keep each row's state when items are added or removed
                        items(state.workouts, key = { it.id }) { workout ->
                            WorkoutItem(
                                workout = workout,
                                onClick = { onWorkoutClick(workout.id) },
                                onDelete = { onDeleteClick(workout) }
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Asks for confirmation before a workout is deleted, so a mis-tap on the trash icon loses nothing. */
@Composable
private fun DeleteWorkoutDialog(
    workout: Workout,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete this workout?") },
        text = {
            Text("${workout.type.label} - ${workout.durationMinutes} min will be removed. This cannot be undone.")
        },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Delete") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

/** Search field plus a scrollable row of filter chips: "All" and one chip per [WorkoutType]. */
@Composable
private fun SearchAndFilterBar(
    query: String,
    selectedType: WorkoutType?,
    onQueryChange: (String) -> Unit,
    onTypeSelected: (WorkoutType?) -> Unit
) {
    Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search notes or type") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedType == null,
                onClick = { onTypeSelected(null) },
                label = { Text("All") }
            )
            WorkoutType.entries.forEach { type ->
                FilterChip(
                    selected = selectedType == type,
                    onClick = { onTypeSelected(type) },
                    label = { Text(type.label) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutListContentPreview() {
    FitTrackTheme {
        WorkoutListContent(
            state = WorkoutListUiState(workouts = PreviewData.workouts, isLoading = false),
            onQueryChange = {}, onTypeSelected = {}, onWorkoutClick = {}, onDeleteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutListEmptyPreview() {
    FitTrackTheme {
        WorkoutListContent(
            state = WorkoutListUiState(isLoading = false),
            onQueryChange = {}, onTypeSelected = {}, onWorkoutClick = {}, onDeleteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutListNoMatchPreview() {
    FitTrackTheme {
        WorkoutListContent(
            state = WorkoutListUiState(query = "swim", selectedType = WorkoutType.SWIMMING, isLoading = false),
            onQueryChange = {}, onTypeSelected = {}, onWorkoutClick = {}, onDeleteClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 400)
@Composable
private fun WorkoutListLandscapePreview() {
    FitTrackTheme {
        WorkoutListContent(
            state = WorkoutListUiState(workouts = PreviewData.workouts, isLoading = false),
            onQueryChange = {}, onTypeSelected = {}, onWorkoutClick = {}, onDeleteClick = {}
        )
    }
}
