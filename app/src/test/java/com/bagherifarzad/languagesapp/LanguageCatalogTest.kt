package com.bagherifarzad.languagesapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LanguageCatalogTest {
    @Test
    fun `word ids are unique across the catalog`() {
        val ids = LanguageCatalog.languages.flatMap { language -> language.words.map { it.id } }

        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun `every language has enough words for quizzes`() {
        assertEquals(4, LanguageCatalog.languages.size)
        assertTrue(LanguageCatalog.languages.all { it.words.size >= 4 })
    }

    @Test
    fun `unknown language code falls back to the default`() {
        assertEquals(LanguageCatalog.languages.first(), LanguageCatalog.byCode("missing"))
    }
}
