package com.nidoham.bondhu.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Bondhu Brand Colors - Modern Social Media Palette
 * Last updated: 2026-03-17
 */

// === Primary Palette ===
val Indigo500 = Color(0xFF6366F1)
val Indigo400 = Color(0xFF818CF8)
val Indigo600 = Color(0xFF4F46E5)

// === Secondary Palette ===
val Teal500 = Color(0xFF14B8A6)
val Teal400 = Color(0xFF2DD4BF)

// === Neutral Scale ===
val Slate50 = Color(0xFFF8FAFC)
val Slate100 = Color(0xFFF1F5F9)
val Slate200 = Color(0xFFE2E8F0)
val Slate400 = Color(0xFF94A3B8)
val Slate600 = Color(0xFF475569)
val Slate700 = Color(0xFF334155)  // Added missing color
val Slate800 = Color(0xFF1E293B)
val Slate900 = Color(0xFF0F172A)

// === Semantic Colors ===
@Suppress("unused")
val SuccessGreen = Color(0xFF22C55E)
@Suppress("unused")
val WarningAmber = Color(0xFFF59E0B)
@Suppress("unused")
val ErrorRose = Color(0xFFF43F5E)
@Suppress("unused")
val InfoSky = Color(0xFF0EA5E9)

// === Light Theme ===
@Suppress("unused")
val LightColorScheme = lightColorScheme(
    primary = Indigo500,
    onPrimary = Color.White,
    primaryContainer = Indigo400,
    onPrimaryContainer = Color.White,

    secondary = Teal500,
    onSecondary = Color.White,
    secondaryContainer = Teal400,
    onSecondaryContainer = Color.White,

    tertiary = InfoSky,
    onTertiary = Color.White,

    background = Slate50,
    onBackground = Slate900,

    surface = Color.White,
    onSurface = Slate800,
    surfaceVariant = Slate100,
    onSurfaceVariant = Slate600,

    error = ErrorRose,
    onError = Color.White,

    outline = Slate200,
    outlineVariant = Slate100,

    surfaceTint = Indigo500,
    inverseSurface = Slate800,
    inverseOnSurface = Slate50,
    inversePrimary = Indigo400,

    scrim = Slate900.copy(alpha = 0.32f)
)

// === Dark Theme ===
@Suppress("unused")
val DarkColorScheme = darkColorScheme(
    primary = Indigo400,
    onPrimary = Slate900,
    primaryContainer = Indigo600,
    onPrimaryContainer = Color.White,

    secondary = Teal400,
    onSecondary = Slate900,
    secondaryContainer = Teal500,
    onSecondaryContainer = Color.White,

    tertiary = InfoSky,
    onTertiary = Slate900,

    background = Slate900,
    onBackground = Slate50,

    surface = Slate800,
    onSurface = Slate100,
    surfaceVariant = Slate700,
    onSurfaceVariant = Slate400,

    error = ErrorRose,
    onError = Slate900,

    outline = Slate600,
    outlineVariant = Slate700,

    surfaceTint = Indigo400,
    inverseSurface = Slate50,
    inverseOnSurface = Slate900,
    inversePrimary = Indigo500,

    scrim = Color.Black.copy(alpha = 0.5f)
)