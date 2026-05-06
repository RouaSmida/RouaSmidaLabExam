package com.example.labexam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.labexam.navigation.AppNavigation
import com.example.labexam.ui.theme.LabExamTheme

enum class AppThemeMode { Bright, Dark }

/**
 * Main Activity - Entry point of the application
 * Sets up the Compose UI and navigation graph
 * Implements Material 3 design with Mediterranean theme
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var themeMode by rememberSaveable { mutableStateOf(AppThemeMode.Bright) }

            LabExamTheme(darkTheme = themeMode == AppThemeMode.Dark, dynamicColor = false) {
                AppNavigation(
                    onThemeChosen = { selectedDark ->
                        themeMode = if (selectedDark) AppThemeMode.Dark else AppThemeMode.Bright
                    }
                )
            }
        }
    }
}
