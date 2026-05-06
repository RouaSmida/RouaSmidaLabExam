package com.example.labexam

import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.model.Question
import com.example.labexam.model.QuizProgress
import com.example.labexam.model.QuizResult
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Test

/**
 * Unit tests for Model data classes
 * Validates Question, QuizProgress, and QuizResult structures
 */
class ModelUnitTest {

    @Test
    fun testQuestionValidation_ValidQuestion() {
        val validQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "Answer B", "Answer C", "Answer D"),
            correctAnswerIndex = 0,
            explanation = "This is the correct answer because...",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertTrue(validQuestion.isValid())
    }

    @Test
    fun testQuestionValidation_InvalidAnswerCount() {
        // Test with 3 answers instead of 4
        val invalidQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "Answer B", "Answer C"),
            correctAnswerIndex = 0,
            explanation = "This is the correct answer",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertFalse(invalidQuestion.isValid())
    }

    @Test
    fun testQuestionValidation_InvalidCorrectAnswerIndex() {
        // Test with correct answer index out of range
        val invalidQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "Answer B", "Answer C", "Answer D"),
            correctAnswerIndex = 4, // Invalid: should be 0-3
            explanation = "This is the correct answer",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertFalse(invalidQuestion.isValid())
    }

    @Test
    fun testQuestionValidation_NegativeCorrectAnswerIndex() {
        val invalidQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "Answer B", "Answer C", "Answer D"),
            correctAnswerIndex = -1, // Invalid
            explanation = "This is the correct answer",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertFalse(invalidQuestion.isValid())
    }

    @Test
    fun testQuestionValidation_BlankQuestionText() {
        val invalidQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "", // Blank
            answers = listOf("Answer A", "Answer B", "Answer C", "Answer D"),
            correctAnswerIndex = 0,
            explanation = "This is the correct answer",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertFalse(invalidQuestion.isValid())
    }

    @Test
    fun testQuestionValidation_BlankAnswer() {
        val invalidQuestion = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "", "Answer C", "Answer D"), // Blank answer
            correctAnswerIndex = 0,
            explanation = "This is the correct answer",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertFalse(invalidQuestion.isValid())
    }

    @Test
    fun testQuestionCreation() {
        val question = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "What is this monument?",
            answers = listOf("Answer A", "Answer B", "Answer C", "Answer D"),
            correctAnswerIndex = 2,
            explanation = "This is the explanation",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertEquals(1, question.id)
        assertEquals("What is this monument?", question.questionText)
        assertEquals(4, question.answers.size)
        assertEquals(2, question.correctAnswerIndex)
        assertEquals("Answer C", question.answers[question.correctAnswerIndex])
    }

    @Test
    fun testQuizProgressCreation() {
        val progress = QuizProgress(
            currentQuestionIndex = 3,
            score = 2,
            totalQuestions = 10,
            selectedAnswerIndex = 1,
            isAnswered = true,
            timeRemaining = 5
        )

        assertEquals(3, progress.currentQuestionIndex)
        assertEquals(2, progress.score)
        assertEquals(10, progress.totalQuestions)
        assertEquals(1, progress.selectedAnswerIndex)
        assertTrue(progress.isAnswered)
        assertEquals(5, progress.timeRemaining)
    }

    @Test
    fun testQuizProgressDefaults() {
        val progress = QuizProgress()

        assertEquals(0, progress.currentQuestionIndex)
        assertEquals(0, progress.score)
        assertEquals(0, progress.totalQuestions)
        assertEquals(-1, progress.selectedAnswerIndex)
        assertFalse(progress.isAnswered)
        assertEquals(20, progress.timeRemaining)
    }

    @Test
    fun testQuizProgressUpdate() {
        var progress = QuizProgress(
            currentQuestionIndex = 0,
            score = 0,
            totalQuestions = 10
        )

        // Simulate progressing through quiz
        progress = progress.copy(
            currentQuestionIndex = 1,
            score = 1,
            selectedAnswerIndex = 2,
            isAnswered = true
        )

        assertEquals(1, progress.currentQuestionIndex)
        assertEquals(1, progress.score)
        assertEquals(2, progress.selectedAnswerIndex)
        assertTrue(progress.isAnswered)
    }

    @Test
    fun testQuizResultCreation() {
        val result = QuizResult(
            finalScore = 8,
            totalQuestions = 10,
            percentage = 80,
            performanceMessage = "Excellent work!"
        )

        assertEquals(8, result.finalScore)
        assertEquals(10, result.totalQuestions)
        assertEquals(80, result.percentage)
        assertEquals("Excellent work!", result.performanceMessage)
    }

    @Test
    fun testQuizResultPercentageCalculation() {
        val testCases = listOf(
            Pair(10, 10) to 100,
            Pair(8, 10) to 80,
            Pair(5, 10) to 50,
            Pair(0, 10) to 0,
            Pair(7, 15) to 46,
        )

        for ((scores, expectedPercentage) in testCases) {
            val result = QuizResult(
                finalScore = scores.first,
                totalQuestions = scores.second,
                percentage = (scores.first * 100) / scores.second,
                performanceMessage = ""
            )
            assertEquals(expectedPercentage, result.percentage)
        }
    }

    @Test
    fun testQuestionDataClass() {
        val question1 = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "Test?",
            answers = listOf("A", "B", "C", "D"),
            correctAnswerIndex = 0,
            explanation = "Explanation",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        val question2 = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "Test?",
            answers = listOf("A", "B", "C", "D"),
            correctAnswerIndex = 0,
            explanation = "Explanation",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        // Data classes should be equal if all properties are equal
        assertEquals(question1, question2)
    }

    @Test
    fun testQuestionCopy() {
        val original = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "Original question?",
            answers = listOf("A", "B", "C", "D"),
            correctAnswerIndex = 0,
            explanation = "Original explanation",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        // Modify one property
        val modified = original.copy(
            questionText = "Modified question?",
            correctAnswerIndex = 1
        )

        assertEquals(1, modified.id)
        assertEquals("Modified question?", modified.questionText)
        assertEquals(1, modified.correctAnswerIndex)
        assertEquals("Original explanation", modified.explanation)
    }

    @Test
    fun testQuestionEquality() {
        val q1 = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "Test",
            answers = listOf("A", "B", "C", "D"),
            correctAnswerIndex = 0,
            explanation = "Test",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        val q2 = q1.copy()
        val q3 = q1.copy(id = 2)

        assertEquals(q1, q2)
        assertFalse(q1 == q3)
    }

    @Test
    fun testAllAnswersPresent() {
        val question = Question(
            id = 1,
            imageResId = android.R.drawable.ic_dialog_info,
            questionText = "Test?",
            answers = listOf("Answer 1", "Answer 2", "Answer 3", "Answer 4"),
            correctAnswerIndex = 2,
            explanation = "Explanation",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        )

        assertEquals(CategoryType.ISLAMIC, question.category)
        assertEquals(Difficulty.EASY, question.difficulty)

        // Verify all answers are present and correct index is within bounds
        assertEquals(4, question.answers.size)
        assertEquals("Answer 3", question.answers[question.correctAnswerIndex])
    }
}

