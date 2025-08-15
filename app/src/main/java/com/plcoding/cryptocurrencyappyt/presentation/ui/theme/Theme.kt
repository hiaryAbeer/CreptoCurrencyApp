package com.plcoding.cryptocurrencyappyt.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorPalette = darkColors(
    primary = ColorPrimary,
    primaryVariant = ColorSecondary,
    secondary = ColorAccent,
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = TextWhite,
    onSurface = TextWhite,
    onPrimary = TextWhite,
    error = ColorError,
    onError = TextWhite
)

private val LightColorPalette = lightColors(
    primary = ColorPrimary,
    primaryVariant = ColorSecondary,
    secondary = ColorAccent,
    background = Color.White,
    surface = Color(0xFFF8FAFC),
    onBackground = Color(0xFF1F2937),
    onSurface = Color(0xFF1F2937),
    onPrimary = TextWhite,
    error = ColorError,
    onError = TextWhite
)

@Composable
fun CryptocurrencyAppYTTheme(darkTheme: Boolean = true, content: @Composable() () -> Unit) {
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colors = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}