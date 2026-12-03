package com.fittrack.feature.workout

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

    // TODO [W3-THINH-01] (a) LaunchedEffect(state.errorMessage): show it with snackbarHostState.showSnackbar(...)
    //   then call viewModel.onErrorShown().
    //   (b) Deleting must ask for confirmation first: keep `workoutToDelete` in remember { mutableStateOf<Workout?>(null) }
    //   and show an AlertDialog ("Delete this workout?" / Delete / Cancel) before calling viewModel.deleteWorkout.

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
            onDeleteClick = viewModel::deleteWorkout,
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
    // TODO [W3-THINH-02] Landscape: use LazyVerticalGrid(GridCells.Fixed(2)) instead of LazyColumn when
    //   LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE.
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

            else -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 88.dp), // room for the FAB
                verticalArrangement = Arrangement.spacedBy(8.dp)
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
