package com.fittrack.feature.progress

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fittrack.ui.preview.PreviewData
import com.fittrack.ui.theme.FitTrackTheme
import java.time.format.TextStyle
import java.util.Locale

/** Simple bar chart of the minutes trained on each of the 7 days (Mon..Sun). */
@Composable
fun WeeklyBarChart(days: List<DayTotal>, modifier: Modifier = Modifier) {
    val barColor = MaterialTheme.colorScheme.primary
    val emptyColor = MaterialTheme.colorScheme.surfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.onSurface)
    val textMeasurer = rememberTextMeasurer()
    val maxMinutes = days.maxOfOrNull { it.minutes } ?: 0

    Canvas(modifier.fillMaxWidth().height(160.dp)) {
        if (days.isEmpty()) return@Canvas

        val slotWidth = size.width / days.size
        val barWidth = slotWidth * 0.5f
        val gap = 4.dp.toPx()
        val textHeight = textMeasurer.measure("Mon", labelStyle).size.height.toFloat()

        val chartTop = textHeight + gap                      // room for the minutes value
        val chartBottom = size.height - textHeight - gap     // room for the day label
        val chartHeight = chartBottom - chartTop

        days.forEachIndexed { index, day ->
            val centerX = slotWidth * index + slotWidth / 2f

            // max of the week = full height; guard max == 0
            val barHeight = if (maxMinutes == 0) 0f else chartHeight * day.minutes / maxMinutes
            val drawnHeight = if (day.minutes > 0) barHeight.coerceAtLeast(2.dp.toPx()) else 2.dp.toPx()

            drawRoundRect(
                color = if (day.minutes > 0) barColor else emptyColor,
                topLeft = Offset(centerX - barWidth / 2f, chartBottom - drawnHeight),
                size = Size(barWidth, drawnHeight),
                cornerRadius = CornerRadius(4.dp.toPx())
            )

            if (day.minutes > 0) {
                val value = textMeasurer.measure(day.minutes.toString(), labelStyle)
                drawText(
                    value,
                    topLeft = Offset(centerX - value.size.width / 2f, chartBottom - drawnHeight - gap - value.size.height)
                )
            }

            val label = textMeasurer.measure(
                day.date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                labelStyle
            )
            drawText(label, topLeft = Offset(centerX - label.size.width / 2f, chartBottom + gap))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyBarChartPreview() {
    FitTrackTheme { WeeklyBarChart(PreviewData.weeklySummary.days) }
}