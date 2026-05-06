package com.example.labexam

import com.example.labexam.data.QuizRepository
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for QuizRepository
 * Tests question data retrieval for all categories and difficulty levels
 */
class QuizRepositoryUnitTest {

    private lateinit var repository: QuizRepository

    @Before
    fun setUp() {
        repository = QuizRepository()
    }

    @Test
    fun testRepositoryInitialization() {
        assertNotNull(repository)
    }

    @Test
    fun testAllCategoriesExist() {
        val categories = repository.getCategories()
        assertEquals(6, categories.size)

        val categoryTypes = categories.map { it.type }
        assertTrue(categoryTypes.contains(CategoryType.ISLAMIC))
        assertTrue(categoryTypes.contains(CategoryType.ROMAN))
        assertTrue(categoryTypes.contains(CategoryType.PUNIC))
        assertTrue(categoryTypes.contains(CategoryType.MODERN))
        assertTrue(categoryTypes.contains(CategoryType.NATURAL))
        assertTrue(categoryTypes.contains(CategoryType.CITIES))
    }

    @Test
    fun testIslamicHeritageTotalQuestions() {
        val categories = repository.getCategories()
        val islamicCategory = categories.find { it.type == CategoryType.ISLAMIC }
        assertNotNull(islamicCategory)
        islamicCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testRomanHeritageTotalQuestions() {
        val categories = repository.getCategories()
        val romanCategory = categories.find { it.type == CategoryType.ROMAN }
        assertNotNull(romanCategory)
        romanCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testPunicHeritageTotalQuestions() {
        val categories = repository.getCategories()
        val punicCategory = categories.find { it.type == CategoryType.PUNIC }
        assertNotNull(punicCategory)
        punicCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testModernHeritageTotalQuestions() {
        val categories = repository.getCategories()
        val modernCategory = categories.find { it.type == CategoryType.MODERN }
        assertNotNull(modernCategory)
        modernCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testNaturalSitesTotalQuestions() {
        val categories = repository.getCategories()
        val naturalCategory = categories.find { it.type == CategoryType.NATURAL }
        assertNotNull(naturalCategory)
        naturalCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testCitiesTotalQuestions() {
        val categories = repository.getCategories()
        val citiesCategory = categories.find { it.type == CategoryType.CITIES }
        assertNotNull(citiesCategory)
        citiesCategory?.let {
            assertEquals(15, it.totalQuestions)
        }
    }

    @Test
    fun testTotalQuestionsCount() {
        // Total should be: 15 * 6 = 90
        val allCategories = repository.getCategories()
        val totalQuestions = allCategories.sumOf { it.totalQuestions }
        assertEquals(90, totalQuestions)
    }

    @Test
    fun testGetQuestionsForCategory() {
        val islamicQuestions = repository.getQuestionsForCategory(CategoryType.ISLAMIC)
        assertEquals(15, islamicQuestions.size)

        val romanQuestions = repository.getQuestionsForCategory(CategoryType.ROMAN)
        assertEquals(15, romanQuestions.size)
    }

    @Test
    fun testGetQuestionsForDifficulty() {
        val easyQuestions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.EASY)
        assertTrue(easyQuestions.isNotEmpty())
        assertTrue(easyQuestions.all { it.difficulty == Difficulty.EASY })

        val mediumQuestions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.MEDIUM)
        assertTrue(mediumQuestions.isNotEmpty())
        assertTrue(mediumQuestions.all { it.difficulty == Difficulty.MEDIUM })

        val hardQuestions = repository.getQuestions(CategoryType.ISLAMIC, Difficulty.HARD)
        assertTrue(hardQuestions.isNotEmpty())
        assertTrue(hardQuestions.all { it.difficulty == Difficulty.HARD })
    }

    @Test
    fun testQuestionHasValidStructure() {
        val questions = repository.getQuestionsForCategory(CategoryType.ISLAMIC)
        for (question in questions) {
            assertTrue(question.isValid())
            assertEquals(4, question.answers.size)
            assertTrue(question.correctAnswerIndex in 0..3)
            assertFalse(question.questionText.isBlank())
            assertTrue(question.answers.all { it.isNotBlank() })
        }
    }

    @Test
    fun testGetQuestionById() {
        val question1 = repository.getQuestionById(1)
        assertNotNull(question1)
        assertEquals(1, question1?.id)

        val question45 = repository.getQuestionById(45)
        assertNotNull(question45)
        assertEquals(45, question45?.id)
    }

    @Test
    fun testGetNonexistentQuestionById() {
        val question = repository.getQuestionById(999)
        assertEquals(null, question)
    }

    @Test
    fun testPerformanceMessages() {
        val excellent = repository.getPerformanceMessage(90)
        assertTrue(excellent.contains("Outstanding"))

        val veryGood = repository.getPerformanceMessage(75)
        assertTrue(veryGood.contains("Excellent"))

        val good = repository.getPerformanceMessage(60)
        assertTrue(good.contains("Good"))

        val notBad = repository.getPerformanceMessage(45)
        assertTrue(notBad.contains("learning"))

        val poor = repository.getPerformanceMessage(30)
        assertTrue(poor.contains("exploring"))
    }

    @Test
    fun testAllCategoriesHaveAllDifficulties() {
        for (category in CategoryType.values()) {
            val easyQuestions = repository.getQuestions(category, Difficulty.EASY)
            val mediumQuestions = repository.getQuestions(category, Difficulty.MEDIUM)
            val hardQuestions = repository.getQuestions(category, Difficulty.HARD)

            assertTrue("Category $category should have EASY questions", easyQuestions.isNotEmpty())
            assertTrue("Category $category should have MEDIUM questions", mediumQuestions.isNotEmpty())
            assertTrue("Category $category should have HARD questions", hardQuestions.isNotEmpty())
        }
    }

    @Test
    fun testQuestionIDsAreUnique() {
        val allQuestions = repository.getQuestionsForCategory(CategoryType.ISLAMIC)
        val ids = allQuestions.map { it.id }
        assertEquals(ids.size, ids.toSet().size)  // No duplicates
    }

    @Test
    fun testCorrectAnswerIndexInRange() {
        for (category in CategoryType.values()) {
            val questions = repository.getQuestionsForCategory(category)
            for (question in questions) {
                assertTrue("Question ${question.id} has invalid correctAnswerIndex",
                    question.correctAnswerIndex in 0..3)
            }
        }
    }

    // Helper to assert not null
    private fun assertNotNull(value: Any?) {
        assertTrue(value != null)
    }
}
