package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ABTalksDarkColorScheme = darkColorScheme(
    primary = BrandPurple,
    onPrimary = BackgroundDark,
    primaryContainer = BrandContainer,
    onPrimaryContainer = Color.White,
    secondary = SecondaryBlueGray,
    onSecondary = BackgroundDark,
    background = BackgroundDark,
    onBackground = TextPrimary,
    surface = SurfaceBase,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceMedium,
    onSurfaceVariant = TextSecondary,
    outline = BorderColor
)

@Composable
fun ABTalksTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ABTalksDarkColorScheme,
        typography = Typography,
        content = content
    )
}

