package com.example.labexam

import com.example.labexam.data.QuizRepository
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.model.Question
import com.example.labexam.model.QuizProgress
import com.example.labexam.viewmodel.QuizViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for QuizViewModel
 * Tests scoring logic, question progression, and quiz state management
 */
class QuizViewModelUnitTest {

    private lateinit var viewModel: QuizViewModel
    private lateinit var repository: QuizRepository

    @Before
    fun setUp() {
        repository = QuizRepository()
        viewModel = QuizViewModel(repository)
    }

    @Test
    fun testInitialization() {
        // Verify quiz initializes with correct total questions
        val progress = viewModel.quizProgress.value
        assertEquals(repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY).size, progress.totalQuestions)
        assertEquals(0, progress.currentQuestionIndex)
        assertEquals(0, progress.score)
        assertEquals(-1, progress.selectedAnswerIndex)
        assertFalse(progress.isAnswered)
    }

    @Test
    fun testGetCurrentQuestion() {
        // Verify we can get current question
        val question = viewModel.getCurrentQuestion()
        assertNotNull(question)
        assertEquals(1, question?.id) // First question should have id 1
    }

    @Test
    fun testSelectCorrectAnswer() {
        // Get first question
        val question = viewModel.getCurrentQuestion()
        val correctAnswerIndex = question?.correctAnswerIndex ?: return

        // Initial score should be 0
        var progress = viewModel.quizProgress.value
        assertEquals(0, progress.score)

        // Select correct answer
        viewModel.selectAnswer(correctAnswerIndex)

        // Score should increase
        progress = viewModel.quizProgress.value
        assertEquals(1, progress.score)
        assertEquals(correctAnswerIndex, progress.selectedAnswerIndex)
        assertTrue(progress.isAnswered)
    }

    @Test
    fun testSelectIncorrectAnswer() {
        // Get first question and correct answer
        val question = viewModel.getCurrentQuestion()
        val correctAnswerIndex = question?.correctAnswerIndex ?: return
        val incorrectAnswerIndex = (correctAnswerIndex + 1) % 4

        // Initial score should be 0
        var progress = viewModel.quizProgress.value
        assertEquals(0, progress.score)

        // Select incorrect answer
        viewModel.selectAnswer(incorrectAnswerIndex)

        // Score should remain 0
        progress = viewModel.quizProgress.value
        assertEquals(0, progress.score)
        assertEquals(incorrectAnswerIndex, progress.selectedAnswerIndex)
        assertTrue(progress.isAnswered)
    }

    @Test
    fun testQuestionProgression() {
        val initialIndex = viewModel.quizProgress.value.currentQuestionIndex
        assertEquals(0, initialIndex)

        // Answer first question
        val question = viewModel.getCurrentQuestion()
        question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }

        // Move to next question
        viewModel.nextQuestion()

        var progress = viewModel.quizProgress.value
        assertEquals(1, progress.currentQuestionIndex)
        assertEquals(1, progress.score)

        // Answer second question
        val nextQuestion = viewModel.getCurrentQuestion()
        nextQuestion?.let { viewModel.selectAnswer(it.correctAnswerIndex) }

        // Move to next question
        viewModel.nextQuestion()

        progress = viewModel.quizProgress.value
        assertEquals(2, progress.currentQuestionIndex)
        assertEquals(2, progress.score)
    }

    @Test
    fun testQuizCompletion() {
        val questions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY)

        // Answer all questions correctly
        for (i in questions.indices) {
            val question = viewModel.getCurrentQuestion()
            question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }

            if (i < questions.size - 1) {
                viewModel.nextQuestion()
            }
        }

        // Finish quiz
        viewModel.finishQuiz()

        // Check result
        val result = viewModel.quizResult.value
        assertNotNull(result)
        result?.let {
            assertEquals(questions.size, it.finalScore)
            assertEquals(questions.size, it.totalQuestions)
            assertEquals(100, it.percentage)
        }
    }

    @Test
    fun testIsCurrentAnswerCorrect() {
        val question = viewModel.getCurrentQuestion()
        val correctAnswerIndex = question?.correctAnswerIndex ?: return

        // Before answering
        assertFalse(viewModel.isCurrentAnswerCorrect())

        // Answer correctly
        viewModel.selectAnswer(correctAnswerIndex)
        assertTrue(viewModel.isCurrentAnswerCorrect())

        // Reset and answer incorrectly
        viewModel.resetQuiz()
        val incorrectAnswerIndex = (correctAnswerIndex + 1) % 4
        viewModel.selectAnswer(incorrectAnswerIndex)
        assertFalse(viewModel.isCurrentAnswerCorrect())
    }

    @Test
    fun testResetQuiz() {
        val question = viewModel.getCurrentQuestion()
        question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }
        viewModel.nextQuestion()

        // Verify state changed
        var progress = viewModel.quizProgress.value
        assertEquals(1, progress.currentQuestionIndex)
        assertEquals(1, progress.score)

        // Reset
        viewModel.resetQuiz()

        // Verify reset
        progress = viewModel.quizProgress.value
        assertEquals(0, progress.currentQuestionIndex)
        assertEquals(0, progress.score)
        assertEquals(-1, progress.selectedAnswerIndex)
        assertFalse(progress.isAnswered)
    }

    @Test
    fun testProgressPercentage() {
        val progress = viewModel.getProgressPercentage()
        assertEquals(1f / repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY).size * 100, progress, 0.1f)

        // Move to next question
        val question = viewModel.getCurrentQuestion()
        question?.let { viewModel.selectAnswer(it.correctAnswerIndex) }
        viewModel.nextQuestion()

        val newProgress = viewModel.getProgressPercentage()
        assertEquals(2f / repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY).size * 100, newProgress, 0.1f)
    }

     @Test
     fun testPerformanceMessage() {
         // Test different score percentages
         assertTrue(repository.getPerformanceMessage(90).contains("Outstanding"))
         assertTrue(repository.getPerformanceMessage(75).contains("Excellent"))
         assertTrue(repository.getPerformanceMessage(60).contains("Good"))
         assertTrue(repository.getPerformanceMessage(45).contains("learning"))
         assertTrue(repository.getPerformanceMessage(30).contains("exploring"))
     }

    @Test
    fun testSelectCategoryAndDifficulty() {
        viewModel.selectCategory(CategoryType.ROMAN)
        viewModel.selectDifficulty(Difficulty.HARD)
        viewModel.startQuiz()

        val settings = viewModel.settings.value
        assertEquals(CategoryType.ROMAN, settings.category)
        assertEquals(Difficulty.HARD, settings.difficulty)
        assertEquals(repository.getQuestions(CategoryType.ROMAN, Difficulty.HARD).size, viewModel.quizProgress.value.totalQuestions)
    }

    @Test
    fun testInvalidAnswerIndex() {
        // Try to select invalid answer index
        val score = viewModel.quizProgress.value.score

        viewModel.selectAnswer(-1)
        assertEquals(score, viewModel.quizProgress.value.score)

        viewModel.selectAnswer(4)
        assertEquals(score, viewModel.quizProgress.value.score)

        viewModel.selectAnswer(5)
        assertEquals(score, viewModel.quizProgress.value.score)
    }

    @Test
    fun testCannotAnswerTwice() {
        val question = viewModel.getCurrentQuestion()
        val correctAnswerIndex = question?.correctAnswerIndex ?: return

        // Answer correctly
        viewModel.selectAnswer(correctAnswerIndex)
        assertEquals(1, viewModel.quizProgress.value.score)

        // Try to answer again with wrong answer
        val incorrectAnswerIndex = (correctAnswerIndex + 1) % 4
        viewModel.selectAnswer(incorrectAnswerIndex)

        // Score should still be 1 (first answer was recorded)
        assertEquals(1, viewModel.quizProgress.value.score)
        assertEquals(correctAnswerIndex, viewModel.quizProgress.value.selectedAnswerIndex)
    }

    // Helper function to assert not null
    private fun assertNotNull(value: Any?) {
        assertTrue(value != null)
    }
}

