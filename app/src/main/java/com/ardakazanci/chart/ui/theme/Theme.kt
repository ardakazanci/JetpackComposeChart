package com.ardakazanci.chart.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    primary = ChartAccentEnd,
    secondary = ChartAccentStart,
    background = ChartBackgroundTop,
    surface = ChartSurface,
    onPrimary = ChartSurface,
    onSecondary = ChartSurface,
    onBackground = ChartOnSurface,
    onSurface = ChartOnSurface
)

@Composable
fun ChartTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
