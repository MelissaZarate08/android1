package com.melzarate.pract3_calculadora.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val RosaCute = Color(0xFFFFB3BA)
private val RosaFuerte = Color(0xFFFF8BA7)
private val Lavanda = Color(0xFFE0BBE4)
private val Melocoton = Color(0xFFFFDAC1)
private val AzulBebe = Color(0xFFBAE1FF)
private val RosaClaro = Color(0xFFFFF0F3)
private val RosaMuyClaro = Color(0xFFFFF5F7)

private val LightColorScheme = lightColorScheme(
    primary = RosaFuerte,
    secondary = Lavanda,
    tertiary = Melocoton,
    background = RosaMuyClaro,
    surface = Color.White,
    primaryContainer = RosaClaro,
    secondaryContainer = Color(0xFFFCE4EC),
    onPrimary = Color.White,
    onSecondary = Color(0xFF5D4037),
    onBackground = Color(0xFF6D4C41),
    onSurface = Color(0xFF6D4C41),
    onPrimaryContainer = Color(0xFFD81B60),
    onSurfaceVariant = Color(0xFFBCAAA4)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFB3D9),
    secondary = Color(0xFFCE93D8),
    tertiary = Color(0xFFFFCC80),
    background = Color(0xFF2D1B2E),
    surface = Color(0xFF3E2639),
    primaryContainer = Color(0xFF6A1B4D),
    onPrimary = Color(0xFF4A0E2E),
    onSecondary = Color.White,
    onBackground = Color(0xFFFFF0F5),
    onSurface = Color(0xFFFFF0F5),
    onSurfaceVariant = Color(0xFFE1BEE7)
)

@Composable
fun Pract3_calculadoraTheme(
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