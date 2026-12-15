package com.example.tictactoe.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Colors for the two players
val XColor = Color(0xFF6C6CF5)  // indigo
val OColor = Color(0xFFF0545A)  // coral red

private val LightColors = lightColorScheme(
    primary = Color(0xFF5B5BD6),
    onPrimary = Color.White,
    background = Color(0xFFF4F4FB),
    surface = Color.White,
    surfaceVariant = Color(0xFFE6E6F4),
    onSurface = Color(0xFF1C1C28),
    onSurfaceVariant = Color(0xFF5E5E73)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9D9DF5),
    onPrimary = Color(0xFF1C1C28),
    background = Color(0xFF14141C),
    surface = Color(0xFF22222E),
    surfaceVariant = Color(0xFF2E2E3D),
    onSurface = Color(0xFFEDEDF5),
    onSurfaceVariant = Color(0xFFB0B0C3)
)

// Our app theme: light or dark colors, following the phone setting
@Composable
fun TicTacToeTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, content = content)
}
