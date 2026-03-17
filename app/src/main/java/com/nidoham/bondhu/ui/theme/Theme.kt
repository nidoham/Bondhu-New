package com.nidoham.bondhu.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/**
 * Bondhu App Theme
 * Supports dynamic colors on Android 12+ with fallback to brand colors
 * Last updated: 2026-03-17
 */

/**
 * Main theme composable for Bondhu app
 *
 * @param darkTheme Whether to use dark theme, defaults to system setting
 * @param dynamicColor Whether to use dynamic colors on Android 12+, defaults to true
 * @param content The content to be themed
 */
@Composable
fun BondhuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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