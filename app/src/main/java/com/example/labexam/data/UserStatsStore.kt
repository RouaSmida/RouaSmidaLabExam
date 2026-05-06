package com.example.labexam.data

import android.content.Context
import com.example.labexam.model.UserStats
import java.time.LocalDate

class UserStatsStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Load persisted stats for menu display and achievements.
    fun load(): UserStats {
        return UserStats(
            totalQuestionsAnswered = prefs.getInt(KEY_TOTAL_ANSWERED, 0),
            totalCorrectAnswers = prefs.getInt(KEY_TOTAL_CORRECT, 0),
            totalQuizzes = prefs.getInt(KEY_TOTAL_QUIZZES, 0),
            currentStreak = prefs.getInt(KEY_CURRENT_STREAK, 0),
            bestStreak = prefs.getInt(KEY_BEST_STREAK, 0),
            lastQuizDate = prefs.getString(KEY_LAST_DATE, null),
            perfectQuizzes = prefs.getInt(KEY_PERFECT_QUIZZES, 0)
        )
    }

    fun updateAfterQuiz(score: Int, totalQuestions: Int, completedAt: LocalDate = LocalDate.now()): UserStats {
        val existing = load()
        val lastDate = existing.lastQuizDate?.let { runCatching { LocalDate.parse(it) }.getOrNull() }

        // Streak increments on consecutive days, resets otherwise.
        val newStreak = when {
            lastDate == null -> 1
            lastDate.isEqual(completedAt) -> existing.currentStreak
            lastDate.plusDays(1).isEqual(completedAt) -> existing.currentStreak + 1
            else -> 1
        }

        val updated = existing.copy(
            totalQuestionsAnswered = existing.totalQuestionsAnswered + totalQuestions,
            totalCorrectAnswers = existing.totalCorrectAnswers + score,
            totalQuizzes = existing.totalQuizzes + 1,
            currentStreak = newStreak,
            bestStreak = maxOf(existing.bestStreak, newStreak),
            lastQuizDate = completedAt.toString(),
            perfectQuizzes = existing.perfectQuizzes + if (score == totalQuestions) 1 else 0
        )

        save(updated)
        return updated
    }

    private fun save(stats: UserStats) {
        // Persist stats in SharedPreferences for quick startup reads.
        prefs.edit()
            .putInt(KEY_TOTAL_ANSWERED, stats.totalQuestionsAnswered)
            .putInt(KEY_TOTAL_CORRECT, stats.totalCorrectAnswers)
            .putInt(KEY_TOTAL_QUIZZES, stats.totalQuizzes)
            .putInt(KEY_CURRENT_STREAK, stats.currentStreak)
            .putInt(KEY_BEST_STREAK, stats.bestStreak)
            .putString(KEY_LAST_DATE, stats.lastQuizDate)
            .putInt(KEY_PERFECT_QUIZZES, stats.perfectQuizzes)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "user_stats"
        private const val KEY_TOTAL_ANSWERED = "total_answered"
        private const val KEY_TOTAL_CORRECT = "total_correct"
        private const val KEY_TOTAL_QUIZZES = "total_quizzes"
        private const val KEY_CURRENT_STREAK = "current_streak"
        private const val KEY_BEST_STREAK = "best_streak"
        private const val KEY_LAST_DATE = "last_quiz_date"
        private const val KEY_PERFECT_QUIZZES = "perfect_quizzes"
    }
}
