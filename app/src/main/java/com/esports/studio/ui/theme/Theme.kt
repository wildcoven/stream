package com.esports.studio.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DeepNavy = Color(0xFF0F172A)
val CardSurface = Color(0xFF1E293B)
val TextWhite = Color(0xF8F9FA)
val AccentBlue = Color(0xFF38BDF8)
val BorderBlue = Color(0xFF334155)

private val ColorScheme = darkColorScheme(
    background = DeepNavy,
    surface = CardSurface,
    onBackground = TextWhite,
    onSurface = TextWhite,
    primary = AccentBlue
)

@Composable
fun EsportsStudioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        content = content
    )
}
