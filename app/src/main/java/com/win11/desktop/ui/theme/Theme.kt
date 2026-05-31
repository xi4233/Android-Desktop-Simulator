package com.win11.desktop.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private fun buildLightScheme(accent: Color): ColorScheme {
    val darkAccent = accent.copy(alpha = 0.8f)
    val lightAccent = accent.copy(alpha = 0.15f)
    return lightColorScheme(
        primary = accent,
        secondary = darkAccent,
        tertiary = accent.copy(red = accent.red * 0.7f, green = accent.green * 0.7f, blue = accent.blue * 0.7f),
        background = Win11SurfaceLight,
        surface = Win11CardLight,
        onPrimary = Win11TextWhite,
        onSecondary = Win11TextWhite,
        onBackground = Win11TextBlack,
        onSurface = Win11TextBlack,
        primaryContainer = lightAccent,
        onPrimaryContainer = accent,
    )
}

private fun buildDarkScheme(accent: Color): ColorScheme {
    val darkAccent = accent.copy(alpha = 0.8f)
    val lightAccent = accent.copy(alpha = 0.2f)
    return darkColorScheme(
        primary = accent,
        secondary = accent.copy(red = accent.red * 0.7f + 0.3f, green = accent.green * 0.7f + 0.3f, blue = accent.blue * 0.7f + 0.3f),
        tertiary = darkAccent,
        background = Win11SurfaceDark,
        surface = Win11CardDark,
        onPrimary = Win11TextWhite,
        onSecondary = Win11TextBlack,
        onBackground = Win11TextWhite,
        onSurface = Win11TextWhite,
        primaryContainer = lightAccent,
        onPrimaryContainer = accent,
    )
}

@Composable
fun Win11DesktopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    accentColorIndex: Int = 0,
    content: @Composable () -> Unit
) {
    val accent = accentColors.getOrElse(accentColorIndex) { AccentBlue }
    val colorScheme = if (darkTheme) buildDarkScheme(accent) else buildLightScheme(accent)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Win11Typography,
        content = content
    )
}
