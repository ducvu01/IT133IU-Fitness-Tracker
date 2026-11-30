package com.fittrack.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF1B8A5A),
    secondary = Color(0xFFFF8F00),
    tertiary = Color(0xFF3949AB)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF6FDBA5),
    secondary = Color(0xFFFFB74D),
    tertiary = Color(0xFF9FA8DA)
)

/** Material 3 theme (light + dark). Colors are intentionally simple; tweak here only. */
@Composable
fun FitTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography(),
        content = content
    )
}
