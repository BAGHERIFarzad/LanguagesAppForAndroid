package com.bagherifarzad.languagesapp

import android.content.Context

class ProgressStore(context: Context) {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    var selectedLanguageCode: String
        get() = preferences.getString(KEY_SELECTED_LANGUAGE, LanguageCatalog.languages.first().code)
            ?: LanguageCatalog.languages.first().code
        set(value) {
            preferences.edit().putString(KEY_SELECTED_LANGUAGE, value).apply()
        }

    fun learnedWordIds(languageCode: String): Set<String> =
        preferences.getStringSet(learnedKey(languageCode), null)?.toSet().orEmpty()

    fun markLearned(languageCode: String, wordId: String) {
        val updated = learnedWordIds(languageCode) + wordId
        preferences.edit()
            .putStringSet(learnedKey(languageCode), updated.toMutableSet())
            .apply()
    }

    fun bestScore(languageCode: String): Int = preferences.getInt(bestScoreKey(languageCode), 0)

    fun recordQuizScore(languageCode: String, score: Int, total: Int): Int {
        require(total > 0) { "Total must be positive" }
        val percentage = score * 100 / total
        val best = maxOf(bestScore(languageCode), percentage)
        preferences.edit().putInt(bestScoreKey(languageCode), best).apply()
        return best
    }

    fun resetProgress(languageCode: String) {
        preferences.edit()
            .remove(learnedKey(languageCode))
            .remove(bestScoreKey(languageCode))
            .apply()
    }

    private fun learnedKey(languageCode: String) = "learned_${languageCode}"

    private fun bestScoreKey(languageCode: String) = "best_score_${languageCode}"

    companion object {
        private const val PREFERENCES_NAME = "linguastep_progress"
        private const val KEY_SELECTED_LANGUAGE = "selected_language"
    }
}
