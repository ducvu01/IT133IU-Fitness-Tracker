package com.fittrack.feature.workout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.di.AppViewModelProvider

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
    // TODO [W1-THINH-02] Show state.workouts in a LazyColumn (key = workout.id) using WorkoutItem.
    //   When the list is empty show a centred empty state ("No workouts yet - tap + to add one").
    // TODO [W2-THINH-05] Above the list add (a) a search OutlinedTextField bound to state.query / onQueryChange
    //   and (b) a horizontally scrollable Row of FilterChip: "All" (null) + one chip per WorkoutType,
    //   selected = (state.selectedType == type), onClick = onTypeSelected(type).
    // TODO [W3-THINH-02] Landscape: use LazyVerticalGrid(GridCells.Fixed(2)) instead of LazyColumn when
    //   LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE.
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("TODO: workout list (${state.workouts.size} items)")
    }
}
