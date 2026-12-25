package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = DarkPalettePrimary,
    onPrimary = Color.White,
    primaryContainer = AttendBlueContainer,
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary = DarkPaletteSecondary,
    onSecondary = Color(0xFF0F172A),
    tertiary = DarkPaletteWarning,
    onTertiary = Color(0xFF0F172A),
    background = DarkPaletteBackground,
    onBackground = Color(0xFFF8FAFC),
    surface = DarkPaletteSurface,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = DarkPaletteSurfaceElevated,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = DarkPaletteCardBorder,
    outlineVariant = DarkPaletteOutlineVariant,
    error = DarkPaletteError,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = AttendBlueDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDBEAFE),
    onPrimaryContainer = AttendBlueDark,
    secondary = Color(0xFF1D4ED8),
    onSecondary = Color.White,
    tertiary = LightPaletteWarning,
    onTertiary = Color.White,
    background = Color(0xFFF8FAFC),
    onBackground = Color(0xFF0F172A),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),
    error = LightPaletteError,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
