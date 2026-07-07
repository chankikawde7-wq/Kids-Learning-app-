package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = BedtimePrimary,
    secondary = BedtimeSecondary,
    tertiary = StarryGold,
    background = DeepUniverseDark,
    surface = GalaxySurface,
    onPrimary = DeepUniverseDark,
    onSecondary = DeepUniverseDark,
    onBackground = SoftPajamaWhite,
    onSurface = SoftPajamaWhite
)

private val LightColorScheme = lightColorScheme(
    primary = SunshinePrimary,
    secondary = BlueSkySecondary,
    tertiary = CoralPlayground,
    background = KidBackgroundLight,
    surface = ToySurfaceLight,
    onPrimary = InkTextDark,
    onSecondary = InkTextDark,
    onBackground = InkTextDark,
    onSurface = InkTextDark
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
