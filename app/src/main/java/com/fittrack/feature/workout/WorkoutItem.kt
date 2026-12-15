package com.fittrack.feature.workout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsBike
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Pool
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.data.model.Workout
import com.fittrack.data.model.WorkoutType
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Short date for the subtitle, e.g. "07/12/26", so the whole line fits on one row of a phone. */
private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yy", Locale.ENGLISH)

/** Picks an icon that matches the kind of workout. */
private fun WorkoutType.icon(): ImageVector = when (this) {
    WorkoutType.RUNNING -> Icons.AutoMirrored.Filled.DirectionsRun
    WorkoutType.CYCLING -> Icons.AutoMirrored.Filled.DirectionsBike
    WorkoutType.WALKING -> Icons.AutoMirrored.Filled.DirectionsWalk
    WorkoutType.SWIMMING -> Icons.Filled.Pool
    WorkoutType.GYM -> Icons.Filled.FitnessCenter
    WorkoutType.YOGA -> Icons.Filled.SelfImprovement
    WorkoutType.OTHER -> Icons.Filled.SportsGymnastics
}

/**
 * One row of the workout list: type icon, title, "duration - calories - date" subtitle,
 * optional notes and a delete button. Tapping the card opens the workout for editing.
 */
@Composable
fun WorkoutItem(
    workout: Workout,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Leading icon inside a coloured circle
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = workout.type.icon(),
                    contentDescription = null, // decorative: the title already says the type
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            // Title, subtitle and notes take the remaining width
            Column(modifier = Modifier.weight(1f)) {
                Text(text = workout.type.label, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${workout.durationMinutes} min  -  ${workout.calories} kcal  -  " +
                        workout.date.format(dateFormatter),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (workout.notes.isNotBlank()) {
                    Text(
                        text = workout.notes,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete workout")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutItemPreview() {
    FitTrackTheme { WorkoutItem(PreviewData.workouts.first(), onClick = {}, onDelete = {}) }
}

@Preview(showBackground = true)
@Composable
private fun WorkoutItemNoNotesPreview() {
    FitTrackTheme { WorkoutItem(PreviewData.workouts.last(), onClick = {}, onDelete = {}) }
}
