package com.clipvault.android.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ClipVault Dark Color Scheme - matching the wireframes
private val ClipVaultDarkColorScheme = darkColorScheme(
    primary = Color(0xFF7C4DFF),       // Purple accent
    onPrimary = Color.White,
    secondary = Color(0xFFFF4081),      // Pink/Red accent
    onSecondary = Color.White,
    tertiary = Color(0xFF00E5FF),       // Cyan accent
    background = Color(0xFF0D1117),     // Deep dark background
    onBackground = Color(0xFFE6EDF3),
    surface = Color(0xFF161B22),        // Card surface
    onSurface = Color(0xFFE6EDF3),
    surfaceVariant = Color(0xFF1C2128), // Slightly lighter surface
    onSurfaceVariant = Color(0xFF8B949E),
    error = Color(0xFFFF5252),
    outline = Color(0xFF30363D),
)

@Composable
fun ClipVaultTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = ClipVaultDarkColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
