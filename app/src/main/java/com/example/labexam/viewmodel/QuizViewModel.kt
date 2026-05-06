package com.example.labexam.viewmodel

import androidx.lifecycle.ViewModel
import com.example.labexam.data.QuizRepository
import com.example.labexam.model.Category
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.model.Question
import com.example.labexam.model.QuizProgress
import com.example.labexam.model.QuizResult
import com.example.labexam.model.QuizSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel managing the quiz game state and logic
 * Follows MVVM architecture pattern
 * Provides state as StateFlow for reactive UI updates
 *
 * @param repository QuizRepository providing quiz data
 */
class QuizViewModel(
    private val repository: QuizRepository = QuizRepository()
) : ViewModel() {

    companion object {
        private const val QUESTION_TIME_SECONDS = 20
    }

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions.asStateFlow()

    private val _categories = MutableStateFlow(repository.getCategories())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _settings = MutableStateFlow(QuizSettings())
    val settings: StateFlow<QuizSettings> = _settings.asStateFlow()

    private val _quizProgress = MutableStateFlow(QuizProgress())
    val quizProgress: StateFlow<QuizProgress> = _quizProgress.asStateFlow()

    private val _quizResult = MutableStateFlow<QuizResult?>(null)
    val quizResult: StateFlow<QuizResult?> = _quizResult.asStateFlow()

    init {
        initializeQuiz()
    }

    /**
     * Initialize the quiz with questions from repository
     */
    private fun initializeQuiz() {
        loadQuestionsForSettings()
    }

    private fun loadQuestionsForSettings() {
        val currentSettings = _settings.value
        val questionsList = repository.getQuestions(currentSettings.category, currentSettings.difficulty)
        _questions.update { questionsList }
        _quizProgress.update {
            // Reset progress when category/difficulty changes or quiz restarts.
            it.copy(
                currentQuestionIndex = 0,
                score = 0,
                totalQuestions = questionsList.size,
                selectedAnswerIndex = -1,
                isAnswered = false,
                timeRemaining = QUESTION_TIME_SECONDS
            )
        }
        _quizResult.update { null }
    }

    /**
     * Select a category to play
     */
    fun selectCategory(categoryType: CategoryType) {
        _settings.update { it.copy(category = categoryType) }
    }

    /**
     * Select difficulty level
     */
    fun selectDifficulty(difficulty: Difficulty) {
        _settings.update { it.copy(difficulty = difficulty) }
    }

    /**
     * Start quiz with current settings
     */
    fun startQuiz() {
        loadQuestionsForSettings()
    }

    /**
     * Select an answer for the current question
     * @param answerIndex The index of the selected answer (0-3)
     */
    fun selectAnswer(answerIndex: Int) {
        if (answerIndex < 0 || answerIndex > 3) return
        if (_quizProgress.value.isAnswered) return

        val currentQuestion = getCurrentQuestion() ?: return
        val isCorrect = answerIndex == currentQuestion.correctAnswerIndex

        _quizProgress.update { progress ->
            progress.copy(
                selectedAnswerIndex = answerIndex,
                isAnswered = true,
                score = if (isCorrect) progress.score + 1 else progress.score
            )
        }
    }

    /**
     * Move to the next question
     */
    fun nextQuestion() {
        val progress = _quizProgress.value
        if (progress.currentQuestionIndex < progress.totalQuestions - 1) {
            _quizProgress.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedAnswerIndex = -1,
                    isAnswered = false,
                    timeRemaining = QUESTION_TIME_SECONDS
                )
            }
        } else {
            // Quiz completed
            finishQuiz()
        }
    }

    /**
     * Get the current question being displayed
     * @return Current Question or null if quiz not initialized
     */
    fun getCurrentQuestion(): Question? {
        val progress = _quizProgress.value
        return if (progress.currentQuestionIndex < _questions.value.size) {
            _questions.value[progress.currentQuestionIndex]
        } else {
            null
        }
    }

    /**
     * Check if the current answer is correct
     * @return true if selected answer matches correct answer
     */
    fun isCurrentAnswerCorrect(): Boolean {
        val progress = _quizProgress.value
        val question = getCurrentQuestion() ?: return false
        return progress.selectedAnswerIndex == question.correctAnswerIndex
    }

    /**
     * Complete the quiz and calculate results
     */
    fun finishQuiz() {
        val progress = _quizProgress.value
        val percentage = if (progress.totalQuestions > 0) {
            (progress.score * 100) / progress.totalQuestions
        } else {
            0
        }

        // Performance text based on final percentage.
        val performanceMessage = repository.getPerformanceMessage(percentage)

        _quizResult.update {
            QuizResult(
                finalScore = progress.score,
                totalQuestions = progress.totalQuestions,
                percentage = percentage,
                performanceMessage = performanceMessage
            )
        }
    }

    /**
     * Reset the quiz to start state
     */
    fun resetQuiz() {
        loadQuestionsForSettings()
    }

    /**
     * Update timer state
     * @param timeRemaining Seconds remaining for current question
     */
    fun updateTimer(timeRemaining: Int) {
        _quizProgress.update { it.copy(timeRemaining = timeRemaining) }
    }

    /**
     * Toggle timer enabled state
     */
    fun toggleTimer(enabled: Boolean) {
        _settings.update { it.copy(isTimerEnabled = enabled) }
    }

    fun toggleSound(enabled: Boolean) {
        _settings.update { it.copy(isSoundEnabled = enabled) }
    }

    fun toggleHaptic(enabled: Boolean) {
        _settings.update { it.copy(isHapticEnabled = enabled) }
    }

    /**
     * Get explanation for current question
     * @return Explanation text
     */
    fun getCurrentExplanation(): String {
        return getCurrentQuestion()?.explanation ?: ""
    }

    /**
     * Check if quiz is complete
     */
    fun isQuizComplete(): Boolean {
        return _quizResult.value != null
    }

    /**
     * Get current progress as percentage (0-100)
     * @return Progress percentage
     */
    fun getProgressPercentage(): Float {
        val progress = _quizProgress.value
        return if (progress.totalQuestions > 0) {
            ((progress.currentQuestionIndex + 1) * 100f) / progress.totalQuestions
        } else {
            0f
        }
    }

    fun getSelectedCategory(): CategoryType {
        return _settings.value.category
    }

    fun getSelectedDifficulty(): Difficulty {
        return _settings.value.difficulty
    }

    fun isTimerEnabled(): Boolean {
        return _settings.value.isTimerEnabled
    }
}
