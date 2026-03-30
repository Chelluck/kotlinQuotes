package com.example.hw_3.ui.theme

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

// Тёмная цветовая схема (основная)
private val DarkColorScheme = darkColorScheme(
    primary = QuotePrimary,
    secondary = QuoteSecondary,
    tertiary = QuoteTertiary,
    background = QuoteBackground,
    surface = QuoteSurface,
    onPrimary = QuoteOnPrimary,
    onSecondary = JokeOnSecondary,
    onTertiary = Color.White,
    onBackground = Color.White.copy(alpha = 0.87f),
    onSurface = Color.White.copy(alpha = 0.87f)
)

// Светлая цветовая схема (используем те же цвета, но фон светлее)
private val LightColorScheme = lightColorScheme(
    primary = QuotePrimary,
    secondary = QuoteSecondary,
    tertiary = QuoteTertiary,
    background = Color(0xFFF5F0EB),      // светлый бежевый
    surface = Color(0xFFFFFFFF),
    onPrimary = QuoteOnPrimary,
    onSecondary = JokeOnSecondary,
    onTertiary = Color(0xFF000000),
    onBackground = Color(0xFF000000),
    onSurface = Color(0xFF000000)
)

@Composable
fun Hw3Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,  // отключаем dynamic color для единообразия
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