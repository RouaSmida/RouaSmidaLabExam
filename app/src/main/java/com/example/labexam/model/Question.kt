package com.example.labexam.model

/**
 * Data class representing a quiz question for Islamic Heritage category
 *
 * @param id Unique identifier for the question
 * @param imageResId Resource ID of the monument image
 * @param questionText The question text to display
 * @param answers List of 4 answer options (must always be 4)
 * @param correctAnswerIndex Index of the correct answer (0-3)
 * @param explanation Explanation shown after answering
 * @param category Category this question belongs to
 * @param difficulty Difficulty level for this question
 */
data class Question(
    val id: Int,
    val imageResId: Int,
    val questionText: String,
    val answers: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String,
    val category: CategoryType,
    val difficulty: Difficulty
) {
    /**
     * Validates that the Question has valid structure
     * @return true if question is valid, false otherwise
     */
    fun isValid(): Boolean {
        return answers.size == 4 &&
               correctAnswerIndex in 0..3 &&
               questionText.isNotBlank() &&
               answers.all { it.isNotBlank() }
    }
}

/**
 * Enum representing quiz categories
 */
enum class CategoryType(val displayName: String) {
    ROMAN("Roman Heritage"),
    ISLAMIC("Islamic Heritage"),
    PUNIC("Punic & Pre-Roman"),
    MODERN("Modern Heritage"),
    NATURAL("Natural & Mixed Sites"),
    CITIES("Cities")
}

/**
 * Enum representing difficulty levels
 */
enum class Difficulty(val displayName: String, val timeSeconds: Int) {
    EASY("Easy", 20),
    MEDIUM("Medium", 20),
    HARD("Hard", 20)
}

/**
 * Data class representing a category of questions
 *
 * @param name The category name (e.g., "Islamic Heritage")
 * @param totalQuestions Total number of questions in this category
 */
data class Category(
    val type: CategoryType,
    val totalQuestions: Int
)

/**
 * Data class representing current quiz settings
 */
data class QuizSettings(
    val category: CategoryType = CategoryType.ISLAMIC,
    val difficulty: Difficulty = Difficulty.EASY,
    val isTimerEnabled: Boolean = true,
    val isSoundEnabled: Boolean = true,
    val isHapticEnabled: Boolean = true
)

/**
 * Data class representing the state of quiz gameplay
 *
 * @param currentQuestionIndex Current question being displayed (0-based)
 * @param score Total points earned so far
 * @param totalQuestions Total number of questions in the quiz
 * @param selectedAnswerIndex Selected answer for current question (-1 if none selected)
 * @param isAnswered Whether the current question has been answered
 * @param timeRemaining Seconds remaining for current question (null if timer disabled)
 */
data class QuizProgress(
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val totalQuestions: Int = 0,
    val selectedAnswerIndex: Int = -1,
    val isAnswered: Boolean = false,
    val timeRemaining: Int = 20
)

/**
 * Data class representing quiz results
 *
 * @param finalScore Total points earned
 * @param totalQuestions Total questions answered
 * @param percentage Score percentage (0-100)
 * @param performanceMessage Message based on percentage
 */
data class QuizResult(
    val finalScore: Int,
    val totalQuestions: Int,
    val percentage: Int,
    val performanceMessage: String
)

