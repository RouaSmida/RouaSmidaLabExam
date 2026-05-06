package com.example.labexam

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.labexam.data.QuizRepository
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.navigation.AppNavigation
import com.example.labexam.navigation.NavigationRoute
import com.example.labexam.ui.theme.LabExamTheme
import com.example.labexam.viewmodel.QuizViewModel
import org.junit.Rule
import org.junit.Test

/**
 * Navigation tests for app navigation flow
 * Tests: Splash -> Menu -> Quiz -> Results
 */
class NavigationUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testSplashScreenDisplayed() {
        composeTestRule.setContent {
            LabExamTheme {
                AppNavigation()
            }
        }

        // Splash screen should be displayed with app title
        composeTestRule.onNodeWithText("Tunisia Heritage Quest")
            .assertIsDisplayed()
    }

    @Test
    fun testSplashToMenuToQuizToResultFlow() {
        val quizViewModel = QuizViewModel(QuizRepository())
        composeTestRule.mainClock.autoAdvance = false

        composeTestRule.setContent {
            LabExamTheme {
                AppNavigation(quizViewModel = quizViewModel)
            }
        }

        composeTestRule.mainClock.advanceTimeBy(3000)

        composeTestRule.onNodeWithText("START QUIZ")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithText(CategoryType.ISLAMIC.displayName)
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithText(Difficulty.EASY.displayName)
            .assertIsDisplayed()
            .performClick()

        composeTestRule.onNodeWithText("START QUIZ")
            .assertIsDisplayed()
            .performClick()

        composeTestRule.runOnIdle {
            val totalQuestions = quizViewModel.questions.value.size
            repeat(totalQuestions) { index ->
                val currentQuestion = quizViewModel.getCurrentQuestion()
                if (currentQuestion != null) {
                    quizViewModel.selectAnswer(currentQuestion.correctAnswerIndex)
                }
                if (index < totalQuestions - 1) {
                    quizViewModel.nextQuestion()
                } else {
                    quizViewModel.finishQuiz()
                }
            }
        }

        composeTestRule.onNodeWithText("Quiz Complete!")
            .assertIsDisplayed()
    }

    @Test
    fun testNavigationRouteCreation() {
        // Test navigation route creation
        val splashRoute = NavigationRoute.Splash.route
        assertEquals("splash", splashRoute)

        val menuRoute = NavigationRoute.Menu.route
        assertEquals("menu", menuRoute)

        val quizRoute = NavigationRoute.Quiz().route
        assertTrue(quizRoute.startsWith("quiz/"))

        val resultRoute = NavigationRoute.Result.route
        assertEquals("result", resultRoute)
    }

    @Test
    fun testNavigationRouteArgument() {
        // Test navigation route with category argument
        val islamicRoute = NavigationRoute.Quiz("Islamic", "Easy").route
        assertEquals("quiz/Islamic/Easy", islamicRoute)

        val romanRoute = NavigationRoute.Quiz("Roman", "Hard").route
        assertEquals("quiz/Roman/Hard", romanRoute)
    }

    @Test
    fun testQuizBaseRoute() {
        // Test that base route correctly expects category parameter
        assertEquals("quiz/{category}/{difficulty}", NavigationRoute.Quiz.BASE_ROUTE)
        assertEquals("category", NavigationRoute.Quiz.CATEGORY_ARG)
        assertEquals("difficulty", NavigationRoute.Quiz.DIFFICULTY_ARG)
    }

    @Test
    fun testNavigationRouteEquality() {
        // Different category parameters should create different routes
        val islamicQuiz1 = NavigationRoute.Quiz("Islamic", "Easy").route
        val islamicQuiz2 = NavigationRoute.Quiz("Islamic", "Easy").route
        assertEquals(islamicQuiz1, islamicQuiz2)

        val islamicQuiz = NavigationRoute.Quiz("Islamic", "Easy").route
        val romanQuiz = NavigationRoute.Quiz("Roman", "Hard").route
        assertFalse(islamicQuiz == romanQuiz)
    }

    @Test
    fun testTopLevelRoutes() {
        val topLevelRoutes = NavigationRoute.getTopLevelRoutes()

        assertTrue(topLevelRoutes.contains("splash"))
        assertTrue(topLevelRoutes.contains("menu"))
        assertTrue(topLevelRoutes.contains("category"))
        assertTrue(topLevelRoutes.contains("result"))
        assertFalse(topLevelRoutes.contains("quiz/Islamic/Easy"))
    }

    // Helper functions
    private fun assertEquals(expected: String, actual: String) {
        assert(expected == actual) { "Expected: $expected, Actual: $actual" }
    }

    private fun assertTrue(condition: Boolean) {
        assert(condition) { "Expected true but was false" }
    }

    private fun assertFalse(condition: Boolean) {
        assert(!condition) { "Expected false but was true" }
    }
}

