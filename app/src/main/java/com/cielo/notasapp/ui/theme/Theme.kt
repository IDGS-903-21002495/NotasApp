package com.cielo.notasapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = PrimaryButton,
    onPrimary = LightText,
    background = DarkSurface,
    surface = DarkSurface,
    onSurface = LightText,
    secondary = SecondaryButton,
    onSecondary = LightText
)

@Composable
fun NotasAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = Typography,
        content = content
    )
}