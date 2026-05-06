package com.example.labexam

import com.example.labexam.data.QuizRepository
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.viewmodel.QuizViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Navigation flow tests
 * Tests the complete quiz flow: Menu -> Category -> Difficulty -> Quiz -> Result
 */
class NavigationFlowTest {

    private lateinit var viewModel: QuizViewModel
    private lateinit var repository: QuizRepository

    @Before
    fun setUp() {
        repository = QuizRepository()
        viewModel = QuizViewModel(repository)
    }

    @Test
    fun testCompleteQuizFlow() {
        // Step 1: Start at Menu (initial state)
        var progress = viewModel.quizProgress.value
        assertEquals(0, progress.currentQuestionIndex)
        assertEquals(0, progress.score)

        // Step 2: Select a category
        viewModel.selectCategory(CategoryType.ISLAMIC)
        var settings = viewModel.settings.value
        assertEquals(CategoryType.ISLAMIC, settings.category)

        // Step 3: Select difficulty
        viewModel.selectDifficulty(Difficulty.EASY)
        settings = viewModel.settings.value
        assertEquals(Difficulty.EASY, settings.difficulty)

        // Step 4: Start quiz
        viewModel.startQuiz()
        progress = viewModel.quizProgress.value
        assertTrue(progress.totalQuestions > 0)

        // Step 5: Play through quiz (answer all questions)
        val totalQuestions = progress.totalQuestions
        for (i in 0 until totalQuestions) {
            val question = viewModel.getCurrentQuestion()
            assertNotNull(question)
            question?.let { q ->
                viewModel.selectAnswer(q.correctAnswerIndex)
                if (i < totalQuestions - 1) {
                    viewModel.nextQuestion()
                }
            }
        }

        // Step 6: Finish quiz
        viewModel.finishQuiz()
        val result = viewModel.quizResult.value
        assertNotNull(result)
        result?.let {
            assertTrue(it.finalScore > 0)
            assertEquals(totalQuestions, it.totalQuestions)
        }
    }

    @Test
    fun testCategorySelection() {
        val categories = listOf(
            CategoryType.ISLAMIC,
            CategoryType.ROMAN,
            CategoryType.PUNIC,
            CategoryType.MODERN,
            CategoryType.NATURAL,
            CategoryType.CITIES
        )

        for (category in categories) {
            viewModel.selectCategory(category)
            assertEquals(category, viewModel.getSelectedCategory())
        }
    }

    @Test
    fun testDifficultySelection() {
        val difficulties = listOf(
            Difficulty.EASY,
            Difficulty.MEDIUM,
            Difficulty.HARD
        )

        for (difficulty in difficulties) {
            viewModel.selectDifficulty(difficulty)
            assertEquals(difficulty, viewModel.getSelectedDifficulty())
        }
    }

    @Test
    fun testQuizProgressionThroughAllDifficulties() {
        for (difficulty in listOf(Difficulty.EASY, Difficulty.MEDIUM, Difficulty.HARD)) {
            viewModel.selectCategory(CategoryType.ISLAMIC)
            viewModel.selectDifficulty(difficulty)
            viewModel.startQuiz()

            val totalQuestions = viewModel.quizProgress.value.totalQuestions
            assertTrue("Difficulty $difficulty should have questions", totalQuestions > 0)

            // Reset for next difficulty
            viewModel.resetQuiz()
        }
    }

    @Test
    fun testAllCategoriesAccessible() {
        val categories = repository.getCategories()

        for (category in categories) {
            viewModel.selectCategory(category.type)
            viewModel.selectDifficulty(Difficulty.EASY)
            viewModel.startQuiz()

            val currentQuestion = viewModel.getCurrentQuestion()
            assertNotNull("Should have questions for category ${category.type}", currentQuestion)
            currentQuestion?.let {
                assertEquals(category.type, it.category)
            }

            viewModel.resetQuiz()
        }
    }

    @Test
    fun testQuizTimerToggle() {
        assertTrue(viewModel.isTimerEnabled())

        viewModel.toggleTimer(false)
        assertFalse(viewModel.isTimerEnabled())

        viewModel.toggleTimer(true)
        assertTrue(viewModel.isTimerEnabled())
    }

    @Test
    fun testScoreCalculation() {
        viewModel.selectCategory(CategoryType.ISLAMIC)
        viewModel.selectDifficulty(Difficulty.EASY)
        viewModel.startQuiz()

        val questions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY)

        // Answer some correctly and some incorrectly
        for (index in questions.indices) {
            val question = viewModel.getCurrentQuestion()
            question?.let { q ->
                val correctAnswerIndex = q.correctAnswerIndex
                val answerToSelect = if (index % 2 == 0) correctAnswerIndex else (correctAnswerIndex + 1) % 4
                viewModel.selectAnswer(answerToSelect)

                if (index < questions.size - 1) {
                    viewModel.nextQuestion()
                }
            }
        }

        viewModel.finishQuiz()
        val result = viewModel.quizResult.value
        assertNotNull(result)
        result?.let {
            // Should have at least some correct answers (answered every other one correctly)
            assertTrue(it.finalScore > 0)
            assertTrue(it.percentage in 0..100)
        }
    }

    @Test
    fun testRetryQuizFromResult() {
        // Complete a quiz
        viewModel.selectCategory(CategoryType.ROMAN)
        viewModel.selectDifficulty(Difficulty.HARD)
        viewModel.startQuiz()

        val questions = repository.getQuestions(CategoryType.ROMAN, Difficulty.HARD)
        for (i in questions.indices) {
            val question = viewModel.getCurrentQuestion()
            question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }
            if (i < questions.size - 1) {
                viewModel.nextQuestion()
            }
        }
        viewModel.finishQuiz()

        // Verify quiz is complete
        assertTrue(viewModel.isQuizComplete())

        // Retry should reset quiz
        viewModel.startQuiz()
        var progress = viewModel.quizProgress.value
        assertEquals(0, progress.currentQuestionIndex)
        assertEquals(0, progress.score)
        assertEquals(-1, progress.selectedAnswerIndex)
        assertFalse(progress.isAnswered)
    }

    @Test
    fun testSelectCategoryAndDifficultyBeforeQuiz() {
        // Setup different category and difficulty combinations
        val categoryDifficultyPairs = listOf(
            CategoryType.ISLAMIC to Difficulty.EASY,
            CategoryType.ROMAN to Difficulty.MEDIUM,
            CategoryType.PUNIC to Difficulty.HARD,
            CategoryType.MODERN to Difficulty.EASY,
            CategoryType.NATURAL to Difficulty.MEDIUM,
            CategoryType.CITIES to Difficulty.HARD
        )

        for ((category, difficulty) in categoryDifficultyPairs) {
            viewModel.selectCategory(category)
            viewModel.selectDifficulty(difficulty)

            val settings = viewModel.settings.value
            assertEquals(category, settings.category)
            assertEquals(difficulty, settings.difficulty)

            viewModel.startQuiz()
            val quizQuestions = repository.getQuestions(category, difficulty)
            assertEquals(quizQuestions.size, viewModel.quizProgress.value.totalQuestions)

            viewModel.resetQuiz()
        }
    }

    @Test
    fun testProgressPercentageCalculation() {
        viewModel.selectCategory(CategoryType.ISLAMIC)
        viewModel.selectDifficulty(Difficulty.EASY)
        viewModel.startQuiz()

        var percentage = viewModel.getProgressPercentage()
        assertTrue(percentage > 0)
        assertTrue(percentage <= 100)

        val question = viewModel.getCurrentQuestion()
        question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }
        viewModel.nextQuestion()

        val newPercentage = viewModel.getProgressPercentage()
        assertTrue(newPercentage > percentage)
    }

    @Test
    fun testExplanationDisplay() {
        viewModel.selectCategory(CategoryType.ISLAMIC)
        viewModel.selectDifficulty(Difficulty.EASY)
        viewModel.startQuiz()

        val question = viewModel.getCurrentQuestion()
        assertNotNull(question)

        val explanation1 = viewModel.getCurrentExplanation()
        assertFalse(explanation1.isBlank())

        question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }

        val explanation2 = viewModel.getCurrentExplanation()
        assertEquals(explanation1, explanation2)
    }
}

