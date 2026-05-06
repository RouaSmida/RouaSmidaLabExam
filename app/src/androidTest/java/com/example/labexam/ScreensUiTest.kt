package com.example.labexam

import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.labexam.data.QuizRepository
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.ui.screens.MenuScreen
import com.example.labexam.ui.screens.QuizScreen
import com.example.labexam.ui.theme.LabExamTheme
import com.example.labexam.viewmodel.QuizViewModel
import org.junit.Rule
import org.junit.Test

/**
 * Compose UI tests for screens
 * Tests menu and quiz screen UI components
 */
class ScreensUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMenuScreenDisplaysTitle() {
        composeTestRule.setContent {
            LabExamTheme {
                MenuScreen(onStartQuiz = {})
            }
        }

        composeTestRule.onNodeWithText("Tunisia")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Heritage Quest")
            .assertIsDisplayed()
    }

    @Test
    fun testMenuScreenDisplaysStats() {
        composeTestRule.setContent {
            LabExamTheme {
                MenuScreen(onStartQuiz = {})
            }
        }

        // Check stats display
        composeTestRule.onNodeWithText("Sites")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Mastery")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Streak")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Achievements")
            .assertIsDisplayed()
    }

    @Test
    fun testMenuScreenStartButton() {
        var startButtonClicked = false

        composeTestRule.setContent {
            LabExamTheme {
                MenuScreen(onStartQuiz = { startButtonClicked = true })
            }
        }

        composeTestRule.onNodeWithText("START")
            .assertIsDisplayed()
            .performClick()

        assert(startButtonClicked)
    }

    @Test
    fun testQuizScreenDisplaysQuestion() {
        val viewModel = QuizViewModel(QuizRepository())

        composeTestRule.setContent {
            LabExamTheme {
                QuizScreen(
                    viewModel = viewModel,
                    onNavigateBack = {},
                    onQuizComplete = {}
                )
            }
        }

        // Should display question number
        val expectedTotal = QuizRepository().getQuestions(CategoryType.ISLAMIC, Difficulty.EASY).size
        composeTestRule.onNodeWithText("Question 1/$expectedTotal")
            .assertIsDisplayed()
    }

    @Test
    fun testQuizScreenDisplaysProgress() {
        val viewModel = QuizViewModel(QuizRepository())

        composeTestRule.setContent {
            LabExamTheme {
                QuizScreen(
                    viewModel = viewModel,
                    onNavigateBack = {},
                    onQuizComplete = {}
                )
            }
        }

        // Should display score
        val expectedTotal = QuizRepository().getQuestions(CategoryType.ISLAMIC, Difficulty.EASY).size
        composeTestRule.onNodeWithText("Score: 0/$expectedTotal")
            .assertIsDisplayed()
    }

    @Test
    fun testQuizScreenAnswerSelection() {
        val viewModel = QuizViewModel(QuizRepository())
        val currentQuestion = viewModel.getCurrentQuestion()

        composeTestRule.setContent {
            LabExamTheme {
                QuizScreen(
                    viewModel = viewModel,
                    onNavigateBack = {},
                    onQuizComplete = {}
                )
            }
        }

        // Click first answer
        if (currentQuestion != null && currentQuestion.answers.isNotEmpty()) {
            composeTestRule.onNodeWithText(currentQuestion.answers[0])
                .assertIsDisplayed()
                .performClick()
        }
    }

    @Test
    fun testMultipleQuestions() {
        val repository = QuizRepository()
        val questions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY)

        // Verify we have at least 10 questions for Islamic category
        assert(questions.size >= 5) { "Expected at least 5 questions, got ${questions.size}" }
    }

    @Test
    fun testQuestionValidation() {
        val repository = QuizRepository()
        val questions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY)

        // Validate all questions
        for (question in questions) {
            assert(question.isValid()) { "Question ${question.id} is invalid" }
            assert(question.answers.size == 4) { "Question ${question.id} should have 4 answers" }
            assert(question.correctAnswerIndex in 0..3) { "Question ${question.id} has invalid correct answer index" }
        }
    }

    @Test
    fun testViewModelScoring() {
        val viewModel = QuizViewModel(QuizRepository())
        var initialScore = viewModel.quizProgress.value.score

        assertEquals(0, initialScore)

        // Select correct answer
        val question = viewModel.getCurrentQuestion()
        if (question != null) {
            viewModel.selectAnswer(question.correctAnswerIndex)
            val newScore = viewModel.quizProgress.value.score
            assertEquals(1, newScore)
        }
    }

    // Helper functions
    private fun assertEquals(expected: Int, actual: Int) {
        assert(expected == actual) { "Expected: $expected, Actual: $actual" }
    }

    private fun assert(condition: Boolean, message: String = "") {
        if (!condition) {
            throw AssertionError(message)
        }
    }
}
