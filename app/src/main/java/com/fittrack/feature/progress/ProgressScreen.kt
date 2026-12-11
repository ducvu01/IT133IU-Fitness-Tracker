package com.fittrack.feature.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fittrack.data.model.Goal
import com.fittrack.di.AppViewModelProvider
import com.fittrack.feature.goal.GoalProgressCard
import com.fittrack.feature.goal.GoalViewModel
import com.fittrack.ui.components.StatCard
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    progressViewModel: ProgressViewModel = viewModel(factory = AppViewModelProvider.Factory),
    goalViewModel: GoalViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by progressViewModel.uiState.collectAsStateWithLifecycle()
    val goalProgress by goalViewModel.goalProgress.observeAsState(GoalProgress())
    val goalError by goalViewModel.error.observeAsState(null)
    var showGoalDialog by remember { mutableStateOf(false) }

    Scaffold(topBar = { TopAppBar(title = { Text("Progress") }) }) { padding ->
        ProgressContent(
            state = state,
            goalProgress = goalProgress,
            onPreviousWeek = progressViewModel::previousWeek,
            onNextWeek = progressViewModel::nextWeek,
            onEditGoal = { showGoalDialog = true },
            modifier = Modifier.padding(padding)
        )
    }

    if (showGoalDialog) {
        EditGoalDialog(
            current = goalProgress.goal,
            errorMessage = goalError,
            onDismiss = {
                goalViewModel.clearError()
                showGoalDialog = false
            },
            onSave = { workouts, minutes ->
                goalViewModel.saveGoal(workouts, minutes, onSuccess = { showGoalDialog = false })
            }
        )
    }
}

/** Stateless layout of the Progress screen (easy to preview). */
@Composable
fun ProgressContent(
    state: ProgressUiState,
    goalProgress: GoalProgress,
    onPreviousWeek: () -> Unit,
    onNextWeek: () -> Unit,
    onEditGoal: () -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO [W3-THANG-02] Landscape: put the chart and the goal card side by side in a Row.
    val dateFormat = DateTimeFormatter.ofPattern("dd MMM", Locale.getDefault())
    val weekEnd = state.weekStart.plusDays(6)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onPreviousWeek) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous week")
            }
            Text(
                text = "${state.weekStart.format(dateFormat)} - ${weekEnd.format(dateFormat)}",
                style = MaterialTheme.typography.titleMedium
            )
            IconButton(onClick = onNextWeek, enabled = !state.isCurrentWeek) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next week")
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatCard("workouts", state.summary.totalWorkouts.toString(), Modifier.weight(1f))
            StatCard("minutes", state.summary.totalMinutes.toString(), Modifier.weight(1f))
            StatCard("calories", state.summary.totalCalories.toString(), Modifier.weight(1f))
        }

        WeeklyBarChart(state.summary.days)

        GoalProgressCard(goalProgress, onEditGoal = onEditGoal)
    }
}

/** Dialog to change the weekly goal. */
@Composable
fun EditGoalDialog(
    current: Goal,
    errorMessage: String?,
    onDismiss: () -> Unit,
    onSave: (weeklyWorkouts: Int, weeklyMinutes: Int) -> Unit
) {
    // TODO [W3-THANG-01] AlertDialog with two OutlinedTextFields (workouts per week, minutes per week; number keyboard,
    //   pre-filled from [current]), shows errorMessage as red supportingText, "Save" button calls
    //   onSave(workouts.toIntOrNull() ?: 0, minutes.toIntOrNull() ?: 0), "Cancel" calls onDismiss.
}

@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
private fun ProgressContentPreview() {
    FitTrackTheme {
        ProgressContent(
            state = ProgressUiState(weekStart = PreviewData.weeklySummary.weekStart, summary = PreviewData.weeklySummary),
            goalProgress = PreviewData.goalProgress,
            onPreviousWeek = {}, onNextWeek = {}, onEditGoal = {}
        )
    }
}