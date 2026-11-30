package com.fittrack.feature.workout

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.data.model.Workout
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme

/** One row of the workout list. */
@Composable
fun WorkoutItem(
    workout: Workout,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO [W1-THINH-01] Build the row inside the Card (make the Card clickable with onClick):
    //   - leading icon in a coloured circle (any Icons.Filled.* you like)
    //   - title = workout.type.label, subtitle = "30 min  -  300 kcal  -  07 Dec 2026"
    //   - notes (maxLines = 1) when not blank
    //   - trailing IconButton(Icons.Filled.Delete) -> onDelete
    Card(modifier) {
        Text("TODO: ${workout.type.label} ${workout.durationMinutes} min", modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutItemPreview() {
    FitTrackTheme { WorkoutItem(PreviewData.workouts.first(), onClick = {}, onDelete = {}) }
}
