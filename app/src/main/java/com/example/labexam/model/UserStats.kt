package com.example.labexam.model

data class UserStats(
    val totalQuestionsAnswered: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val totalQuizzes: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val lastQuizDate: String? = null,
    val perfectQuizzes: Int = 0
) {
    val masteryPercent: Int
        get() = if (totalQuestionsAnswered > 0) {
            (totalCorrectAnswers * 100) / totalQuestionsAnswered
        } else {
            0
        }

    val achievementsUnlocked: Int
        get() {
            var count = 0
            if (totalQuizzes >= 1) count += 1
            if (perfectQuizzes >= 1) count += 1
            if (bestStreak >= 3) count += 1
            if (masteryPercent >= 80) count += 1
            return count
        }
}

