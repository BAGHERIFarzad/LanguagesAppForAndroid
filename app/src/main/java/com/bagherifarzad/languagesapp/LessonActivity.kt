package com.bagherifarzad.languagesapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class LessonActivity : Activity() {
    private lateinit var store: ProgressStore
    private lateinit var language: Language
    private lateinit var lessonTitle: TextView
    private lateinit var wordCountText: TextView
    private lateinit var englishText: TextView
    private lateinit var wordText: TextView
    private lateinit var exampleText: TextView
    private lateinit var exampleTranslationText: TextView
    private lateinit var lessonProgressText: TextView
    private lateinit var markLearnedButton: Button
    private lateinit var nextButton: Button

    private var index = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lesson)

        store = ProgressStore(this)
        language = LanguageCatalog.byCode(
            intent.getStringExtra(EXTRA_LANGUAGE_CODE) ?: LanguageCatalog.languages.first().code
        )

        lessonTitle = findViewById(R.id.lessonTitle)
        wordCountText = findViewById(R.id.wordCountText)
        englishText = findViewById(R.id.englishText)
        wordText = findViewById(R.id.wordText)
        exampleText = findViewById(R.id.exampleText)
        exampleTranslationText = findViewById(R.id.exampleTranslationText)
        lessonProgressText = findViewById(R.id.lessonProgressText)
        markLearnedButton = findViewById(R.id.markLearnedButton)
        nextButton = findViewById(R.id.nextButton)

        markLearnedButton.setOnClickListener {
            store.markLearned(language.code, language.words[index].id)
            showWord()
        }

        nextButton.setOnClickListener {
            if (index < language.words.lastIndex) {
                index += 1
                showWord()
            } else {
                finish()
            }
        }

        showWord()
    }

    private fun showWord() {
        val word = language.words[index]
        val learnedIds = store.learnedWordIds(language.code)
        val isLearned = word.id in learnedIds

        lessonTitle.text = getString(R.string.lesson_title, language.name)
        wordCountText.text = getString(R.string.word_position, index + 1, language.words.size)
        englishText.text = word.english
        wordText.text = word.translated
        exampleText.text = word.example
        exampleTranslationText.text = word.exampleEnglish
        lessonProgressText.text = resources.getQuantityString(
            R.plurals.learned_count,
            learnedIds.size,
            learnedIds.size,
            language.words.size
        )
        markLearnedButton.text = if (isLearned) {
            getString(R.string.learned)
        } else {
            getString(R.string.mark_as_learned)
        }
        markLearnedButton.isEnabled = !isLearned
        nextButton.text = if (index == language.words.lastIndex) {
            getString(R.string.finish_lesson)
        } else {
            getString(R.string.next_word)
        }
    }

    companion object {
        const val EXTRA_LANGUAGE_CODE = "com.bagherifarzad.languagesapp.extra.LANGUAGE_CODE"
    }
}
