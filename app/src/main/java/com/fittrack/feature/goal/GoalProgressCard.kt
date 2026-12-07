package com.fittrack.feature.goal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.feature.progress.GoalProgress
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme

/**
 * Card showing this week's goal progress. Reused by the Home and Progress screens.
 * [onEditGoal] == null hides the "Edit goal" button (Home), non-null shows it (Progress).
 */
@Composable
fun GoalProgressCard(
    progress: GoalProgress,
    modifier: Modifier = Modifier,
    onEditGoal: (() -> Unit)? = null
) {
    Card(modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Weekly goal", style = MaterialTheme.typography.titleMedium)
                if (onEditGoal != null) {
                    TextButton(onClick = onEditGoal) { Text("Edit goal") }
                }
            }

            GoalRow(
                text = "${progress.workoutsDone} / ${progress.goal.weeklyWorkouts} workouts",
                fraction = progress.workoutFraction
            )
            GoalRow(
                text = "${progress.minutesDone} / ${progress.goal.weeklyMinutes} min",
                fraction = progress.minuteFraction
            )

            if (progress.isAchieved) {
                Text(
                    text = "Goal achieved!",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun GoalRow(text: String, fraction: Float) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(text, style = MaterialTheme.typography.bodyMedium)
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GoalProgressCardPreview() {
    FitTrackTheme { GoalProgressCard(PreviewData.goalProgress, onEditGoal = {}) }
}