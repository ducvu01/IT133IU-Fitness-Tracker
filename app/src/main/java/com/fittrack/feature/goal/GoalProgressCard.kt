package com.fittrack.feature.goal

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
    // TODO [W1-THANG-03] Replace this placeholder with the real card:
    //   - title "Weekly goal"
    //   - LinearProgressIndicator for workouts  + text "2 / 3 workouts"
    //   - LinearProgressIndicator for minutes   + text "90 / 150 min"
    //   - if progress.isAchieved show a "Goal achieved!" label
    //   - if onEditGoal != null show a TextButton("Edit goal")
    Card(modifier) {
        Text("TODO: goal progress card", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun GoalProgressCardPreview() {
    FitTrackTheme { GoalProgressCard(PreviewData.goalProgress, onEditGoal = {}) }
}
