package com.example.mybookshelf.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LevelUpColors = darkColorScheme(
    primary = Secondary,
    onPrimary = Color(0xFF111722),
    secondary = Secondary,
    background = Color(0xFF10151F),
    surface = Color(0xFF202633),
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun MyBookshelfTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LevelUpColors,
        typography = Typography,
        content = content
    )
}
