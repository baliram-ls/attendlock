package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

internal val DarkPalettePrimary = Color(0xFF3B82F6)
internal val DarkPaletteSecondary = Color(0xFF60A5FA)
internal val DarkPaletteSuccess = Color(0xFF10B981)
internal val LightPaletteSuccess = Color(0xFF047857)
internal val DarkPaletteError = Color(0xFFEF4444)
internal val LightPaletteError = Color(0xFFB91C1C)
internal val DarkPaletteWarning = Color(0xFFF59E0B)
internal val LightPaletteWarning = Color(0xFFB45309)

@get:Composable
val AttendBluePrimary: Color
    get() = MaterialTheme.colorScheme.primary

@get:Composable
val AttendBlueSecondary: Color
    get() = MaterialTheme.colorScheme.secondary

val AttendBlueDark = Color(0xFF2563EB)
val AttendBlueContainer = Color(0x263B82F6)

internal val DarkPaletteBackground = Color(0xFF050505)
internal val DarkPaletteSurface = Color(0xFF121214)
internal val DarkPaletteSurfaceElevated = Color(0xFF1A1A1C)
internal val DarkPaletteCardBorder = Color(0x14FFFFFF)
internal val DarkPaletteOutlineVariant = Color(0xFF334155)

@get:Composable
val DarkBackground: Color
    get() = MaterialTheme.colorScheme.background

@get:Composable
val DarkSurface: Color
    get() = MaterialTheme.colorScheme.surface

@get:Composable
val DarkSurfaceElevated: Color
    get() = MaterialTheme.colorScheme.surfaceVariant

@get:Composable
val DarkCardBorder: Color
    get() = MaterialTheme.colorScheme.outline

@get:Composable
val BottomNavBg: Color
    get() = MaterialTheme.colorScheme.surface

@get:Composable
val TextPrimary: Color
    get() = MaterialTheme.colorScheme.onSurface

@get:Composable
val TextSecondary: Color
    get() = MaterialTheme.colorScheme.onSurfaceVariant

@get:Composable
val TextMuted: Color
    get() = MaterialTheme.colorScheme.onSurfaceVariant

@get:Composable
val StatusPresent: Color
    get() = if (MaterialTheme.colorScheme.background.luminance() < 0.5f) {
        DarkPaletteSuccess
    } else {
        LightPaletteSuccess
    }

val StatusPresentBg = Color(0x2210B981)

@get:Composable
val StatusAbsent: Color
    get() = MaterialTheme.colorScheme.error

val StatusAbsentBg = Color(0x22EF4444)

@get:Composable
val StatusBunked: Color
    get() = MaterialTheme.colorScheme.tertiary

val StatusBunkedBg = Color(0x22F59E0B)

@get:Composable
val StatusCancelled: Color
    get() = MaterialTheme.colorScheme.onSurfaceVariant

val StatusCancelledBg = Color(0x2264748B)

val ChartBlue = Color(0xFF3B82F6)
val ChartGreen = Color(0xFF10B981)
val ChartRed = Color(0xFFEF4444)
val ChartAmber = Color(0xFFF59E0B)
val ChartPurple = Color(0xFF8B5CF6)
val ChartPink = Color(0xFFEC4899)
