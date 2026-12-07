package com.fittrack.feature.home

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.di.AppViewModelProvider
import com.fittrack.feature.goal.GoalProgressCard
import com.fittrack.feature.goal.GoalViewModel
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.ui.components.StatCard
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
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatCard(label = "workouts", value = "${state.todayWorkouts}", modifier = Modifier.weight(1f))
                    StatCard(label = "minutes", value = "${state.todayMinutes}", modifier = Modifier.weight(1f))
                    StatCard(label = "calories", value = "${state.todayCalories}", modifier = Modifier.weight(1f))
                }
                GoalProgressCard(
                    progress = goalProgress,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatCard(label = "workouts", value = "${state.todayWorkouts}", modifier = Modifier.weight(1f))
                StatCard(label = "minutes", value = "${state.todayMinutes}", modifier = Modifier.weight(1f))
                StatCard(label = "calories", value = "${state.todayCalories}", modifier = Modifier.weight(1f))
            }
            GoalProgressCard(
                progress = goalProgress,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Text(
            text = "🔥 ${state.streak} day streak",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Button(
            onClick = onAddWorkout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add workout")
        }

        Text(
            text = "Recent workouts",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        if (state.recentWorkouts.isEmpty()) {
            Text(
                text = "No recent workouts",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            state.recentWorkouts.take(3).forEach { workout ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = workout.type.label,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${workout.durationMinutes} min",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = workout.date.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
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
