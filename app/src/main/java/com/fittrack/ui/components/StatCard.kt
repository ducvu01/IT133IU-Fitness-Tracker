package com.fittrack.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.ui.theme.FitTrackTheme

/** Small card with a big [value] and a [label] under it (e.g. "45" / "minutes"). */
@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    // TODO [W1-LONG-01] Style it: value in MaterialTheme.typography.headlineMedium (bold, primary colour),
    //   label in labelMedium, content centred, use CardDefaults.cardColors(containerColor = surfaceVariant)
    Card(modifier) {
        Column(Modifier.padding(12.dp)) {
            Text(value)
            Text(label)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StatCardPreview() {
    FitTrackTheme { StatCard(label = "minutes", value = "45") }
}
