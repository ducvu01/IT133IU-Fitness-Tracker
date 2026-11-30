package com.fittrack.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.di.AppViewModelProvider
import com.fittrack.feature.goal.GoalViewModel
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onAddWorkout: () -> Unit,
    homeViewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory),
    goalViewModel: GoalViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by homeViewModel.uiState.collectAsStateWithLifecycle()
    // GoalViewModel exposes LiveData -> observeAsState turns it into Compose state
    val goalProgress by goalViewModel.goalProgress.observeAsState(GoalProgress())

    Scaffold(topBar = { TopAppBar(title = { Text("FitTrack") }) }) { padding ->
        HomeContent(
            state = state,
            goalProgress = goalProgress,
            onAddWorkout = onAddWorkout,
            modifier = Modifier.padding(padding)
        )
    }
}

/** Stateless layout of the dashboard (easy to preview). */
@Composable
fun HomeContent(
    state: HomeUiState,
    goalProgress: GoalProgress,
    onAddWorkout: () -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO [W1-LONG-02] Build the dashboard (scrollable Column):
    //   - Row of 3 StatCard: today's workouts / minutes / calories
    //   - GoalProgressCard(goalProgress)
    //   - streak text, e.g. "5 day streak"
    //   - "Recent workouts" title + up to 3 simple rows (type label, minutes, date) from state.recentWorkouts
    //   - Button("Add workout", onClick = onAddWorkout)
    // TODO [W3-LONG-03] In landscape (LocalConfiguration.current.orientation == ORIENTATION_LANDSCAPE)
    //   show the stat cards + goal card side by side in a Row instead of stacked in a Column.
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("TODO: home dashboard (today: ${state.todayMinutes} min)")
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
private fun HomeContentPreview() {
    FitTrackTheme {
        HomeContent(
            state = HomeUiState(todayWorkouts = 1, todayMinutes = 30, todayCalories = 300, streak = 3, recentWorkouts = PreviewData.workouts),
            goalProgress = PreviewData.goalProgress,
            onAddWorkout = {}
        )
    }
}
