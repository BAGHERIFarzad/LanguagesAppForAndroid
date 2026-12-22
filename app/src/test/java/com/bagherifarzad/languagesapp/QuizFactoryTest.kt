package com.bagherifarzad.languagesapp

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizFactoryTest {
    @Test
    fun `quiz questions contain four unique options`() {
        val language = LanguageCatalog.byCode("es")
        val questions = QuizFactory.create(language, count = 5, random = Random(7))

        assertEquals(5, questions.size)
        questions.forEach { question ->
            assertEquals(4, question.options.size)
            assertEquals(4, question.options.toSet().size)
            assertTrue(question.correctAnswer in question.options)
        }
    }

    @Test
    fun `same seed produces the same quiz`() {
        val language = LanguageCatalog.byCode("fr")

        val first = QuizFactory.create(language, random = Random(42))
        val second = QuizFactory.create(language, random = Random(42))

        assertEquals(first, second)
    }

    @Test
    fun `question count is limited by vocabulary size`() {
        val language = LanguageCatalog.byCode("de").copy(words = LanguageCatalog.byCode("de").words.take(4))

        assertEquals(4, QuizFactory.create(language, count = 5, random = Random(1)).size)
    }

    @Test
    fun `answer validation uses the correct translation`() {
        val question = QuizFactory.create(LanguageCatalog.byCode("it"), random = Random(3)).first()

        assertTrue(question.isCorrect(question.correctAnswer))
        assertFalse(question.isCorrect("wrong answer"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `question count must be positive`() {
        QuizFactory.create(LanguageCatalog.byCode("es"), count = 0, random = Random(1))
    }
}
