package com.example.labexam.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.labexam.ui.screens.CategorySelectionScreen
import com.example.labexam.ui.screens.DifficultyScreen
import com.example.labexam.ui.screens.MenuScreen
import com.example.labexam.ui.screens.QuizScreen
import com.example.labexam.ui.screens.ResultsScreen
import com.example.labexam.ui.screens.SplashScreen
import com.example.labexam.viewmodel.QuizViewModel

/**
 * Main navigation graph for the app
 * Handles navigation between all screens: Splash -> Menu -> Quiz -> Results
 */
@Composable
fun AppNavigation(onThemeChosen: (Boolean) -> Unit = {}) {
    val navController = rememberNavController()
    val quizViewModel: QuizViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = NavigationRoute.Splash.route
    ) {
        // Splash Screen
        composable(NavigationRoute.Splash.route) {
            SplashScreen(
                onNavigateToMenu = {
                    navController.navigate(NavigationRoute.Menu.route) {
                        popUpTo(NavigationRoute.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Main Menu Screen
        composable(NavigationRoute.Menu.route) {
            MenuScreen(
                onStartQuiz = {
                    navController.navigate(NavigationRoute.Category.route)
                },
                onThemeChosen = onThemeChosen
            )
        }

        // Category Selection Screen
        composable(NavigationRoute.Category.route) {
            CategorySelectionScreen(
                viewModel = quizViewModel,
                onNavigateBack = { navController.popBackStack() },
                onCategorySelected = {
                    navController.navigate(NavigationRoute.Difficulty.route)
                }
            )
        }

        // Difficulty Selection Screen
        composable(NavigationRoute.Difficulty.route) {
            DifficultyScreen(
                viewModel = quizViewModel,
                onNavigateBack = { navController.popBackStack() },
                onStartQuiz = {
                    quizViewModel.startQuiz()
                    val category = quizViewModel.getSelectedCategory().name
                    val difficulty = quizViewModel.getSelectedDifficulty().name
                    navController.navigate(NavigationRoute.Quiz(category, difficulty).route)
                }
            )
        }

        // Quiz Screen
        composable(NavigationRoute.Quiz.BASE_ROUTE) {
            QuizScreen(
                viewModel = quizViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onQuizComplete = {
                    navController.navigate(NavigationRoute.Result.route)
                }
            )
        }

        // Results Screen
        composable(NavigationRoute.Result.route) {
            ResultsScreen(
                viewModel = quizViewModel,
                onRetryQuiz = {
                    val category = quizViewModel.getSelectedCategory().name
                    val difficulty = quizViewModel.getSelectedDifficulty().name
                    navController.navigate(NavigationRoute.Quiz(category, difficulty).route) {
                        popUpTo(NavigationRoute.Result.route) { inclusive = true }
                    }
                },
                onReturnToCategory = {
                    navController.navigate(NavigationRoute.Category.route) {
                        popUpTo(NavigationRoute.Result.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

