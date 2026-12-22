package com.bagherifarzad.languagesapp

import kotlin.random.Random

data class QuizQuestion(
    val word: Word,
    val options: List<String>,
    val correctAnswer: String
) {
    fun isCorrect(answer: String): Boolean = answer == correctAnswer
}

object QuizFactory {
    fun create(
        language: Language,
        count: Int = 5,
        random: Random = Random.Default
    ): List<QuizQuestion> {
        require(count > 0) { "Question count must be positive" }
        require(language.words.size >= 4) { "At least four words are required" }

        return language.words.shuffled(random)
            .take(minOf(count, language.words.size))
            .map { word ->
                val distractors = language.words
                    .filter { it.id != word.id }
                    .shuffled(random)
                    .take(3)
                    .map { it.translated }
                val options = (distractors + word.translated).shuffled(random)
                QuizQuestion(word, options, word.translated)
            }
    }
}
