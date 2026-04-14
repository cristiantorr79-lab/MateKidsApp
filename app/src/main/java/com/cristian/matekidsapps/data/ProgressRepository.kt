package com.cristian.matekidsapps.data

import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth

class ProgressRepository(private val context: Context) {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()

    private fun getCurrentUserId(): String {
        return firebaseAuth.currentUser?.uid ?: "guest"
    }

    private fun getUserSharedPreferences(): SharedPreferences {
        return context.getSharedPreferences(
            "matekids_progress_${getCurrentUserId()}",
            Context.MODE_PRIVATE
        )
    }

    fun saveGameResult(score: Int, total: Int) {
        val sharedPreferences = getUserSharedPreferences()

        val gamesPlayed = sharedPreferences.getInt(KEY_GAMES_PLAYED, 0) + 1
        val totalCorrectAnswers = sharedPreferences.getInt(KEY_TOTAL_CORRECT_ANSWERS, 0) + score
        val totalQuestionsAnswered = sharedPreferences.getInt(KEY_TOTAL_QUESTIONS_ANSWERED, 0) + total
        val bestScore = sharedPreferences.getInt(KEY_BEST_SCORE, 0)

        sharedPreferences.edit()
            .putInt(KEY_GAMES_PLAYED, gamesPlayed)
            .putInt(KEY_TOTAL_CORRECT_ANSWERS, totalCorrectAnswers)
            .putInt(KEY_TOTAL_QUESTIONS_ANSWERED, totalQuestionsAnswered)
            .putInt(KEY_BEST_SCORE, maxOf(bestScore, score))
            .apply()
    }

    fun saveLevelProgress(
        level: Int,
        passedLevel: Boolean,
        isLastLevel: Boolean,
        score: Int,
        total: Int
    ) {
        saveGameResult(score, total)

        if (passedLevel) {
            val sharedPreferences = getUserSharedPreferences()
            val currentUnlockedLevel = getLastUnlockedLevel()

            val nextUnlockedLevel = if (isLastLevel) {
                10
            } else {
                (level + 1).coerceAtMost(10)
            }

            sharedPreferences.edit()
                .putInt(KEY_LAST_UNLOCKED_LEVEL, maxOf(currentUnlockedLevel, nextUnlockedLevel))
                .apply()
        }
    }

    fun getGamesPlayed(): Int {
        return getUserSharedPreferences().getInt(KEY_GAMES_PLAYED, 0)
    }

    fun getBestScore(): Int {
        return getUserSharedPreferences().getInt(KEY_BEST_SCORE, 0)
    }

    fun getTotalCorrectAnswers(): Int {
        return getUserSharedPreferences().getInt(KEY_TOTAL_CORRECT_ANSWERS, 0)
    }

    fun getTotalQuestionsAnswered(): Int {
        return getUserSharedPreferences().getInt(KEY_TOTAL_QUESTIONS_ANSWERED, 0)
    }

    fun getAccuracyPercentage(): Int {
        val totalQuestions = getTotalQuestionsAnswered()
        if (totalQuestions == 0) return 0

        val totalCorrect = getTotalCorrectAnswers()
        return ((totalCorrect * 100.0) / totalQuestions).toInt()
    }

    fun getLastUnlockedLevel(): Int {
        return getUserSharedPreferences().getInt(KEY_LAST_UNLOCKED_LEVEL, 1)
    }

    companion object {
        private const val KEY_GAMES_PLAYED = "games_played"
        private const val KEY_BEST_SCORE = "best_score"
        private const val KEY_TOTAL_CORRECT_ANSWERS = "total_correct_answers"
        private const val KEY_TOTAL_QUESTIONS_ANSWERED = "total_questions_answered"
        private const val KEY_LAST_UNLOCKED_LEVEL = "last_unlocked_level"
    }
}

