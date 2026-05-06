package com.example.labexam.ui.theme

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
    primary = MediterraneanBlue,
    onPrimary = Color.White,
    secondary = ClayDark,
    onSecondary = Color.White,
    tertiary = ClayDark,
    background = SandDark,
    onBackground = Color(0xFFF2F4F6),
    surface = SurfaceDark,
    onSurface = Color(0xFFF2F4F6),
    surfaceVariant = Color(0xFF2A3239),
    onSurfaceVariant = Color(0xFFD0D7DE)
)

private val LightColorScheme = lightColorScheme(
    primary = MediterraneanBlue,
    onPrimary = Color.White,
    secondary = Clay,
    onSecondary = Color(0xFF2B1D18),
    tertiary = Clay,
    background = Sand,
    onBackground = Color(0xFF162027),
    surface = SurfaceLight,
    onSurface = Color(0xFF162027),
    surfaceVariant = Color(0xFFE8DFD6),
    onSurfaceVariant = Color(0xFF55626B)

    /* Other default colors to override

    */
)

@Composable
fun LabExamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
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