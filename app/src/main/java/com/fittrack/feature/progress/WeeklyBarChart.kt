package com.fittrack.feature.progress

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme

/** Simple bar chart of the minutes trained on each of the 7 days (Mon..Sun). */
@Composable
fun WeeklyBarChart(days: List<DayTotal>, modifier: Modifier = Modifier) {
    // TODO [W2-THANG-03] Draw the chart with Compose Canvas (no external library):
    //   - one bar per DayTotal, bar height proportional to minutes (the max of the week = full height; guard max == 0)
    //   - day label under each bar (Mon, Tue, ... use date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()))
    //   - minutes value above the bar when > 0
    //   - colours from MaterialTheme.colorScheme
    Box(modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
        Text("TODO: weekly bar chart")
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyBarChartPreview() {
    FitTrackTheme { WeeklyBarChart(PreviewData.weeklySummary.days) }
}
