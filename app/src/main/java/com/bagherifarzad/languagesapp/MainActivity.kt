package com.bagherifarzad.languagesapp

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var store: ProgressStore
    private lateinit var languageSpinner: Spinner
    private lateinit var progressText: TextView

    private val languageCodes = LanguageCatalog.languages.map { it.code }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        store = ProgressStore(this)
        languageSpinner = findViewById(R.id.languageSpinner)
        progressText = findViewById(R.id.progressText)
        val lessonButton = findViewById<Button>(R.id.lessonButton)
        val quizButton = findViewById<Button>(R.id.quizButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        languageSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            LanguageCatalog.languages.map { it.name }
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        val savedIndex = languageCodes.indexOf(store.selectedLanguageCode).coerceAtLeast(0)
        languageSpinner.setSelection(savedIndex)
        languageSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                store.selectedLanguageCode = languageCodes[position]
                updateProgress()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }

        lessonButton.setOnClickListener {
            startActivity(
                Intent(this, LessonActivity::class.java)
                    .putExtra(LessonActivity.EXTRA_LANGUAGE_CODE, selectedLanguage().code)
            )
        }

        quizButton.setOnClickListener {
            startActivity(
                Intent(this, QuizActivity::class.java)
                    .putExtra(QuizActivity.EXTRA_LANGUAGE_CODE, selectedLanguage().code)
            )
        }

        resetButton.setOnClickListener {
            val language = selectedLanguage()
            AlertDialog.Builder(this)
                .setTitle(R.string.reset_progress)
                .setMessage(getString(R.string.reset_confirmation, language.name))
                .setPositiveButton(R.string.reset_progress) { _, _ ->
                    store.resetProgress(language.code)
                    updateProgress()
                }
                .setNegativeButton(android.R.string.cancel, null)
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::progressText.isInitialized) {
            updateProgress()
        }
    }

    private fun selectedLanguage(): Language =
        LanguageCatalog.byCode(languageCodes[languageSpinner.selectedItemPosition])

    private fun updateProgress() {
        val language = selectedLanguage()
        val learned = store.learnedWordIds(language.code).size
        val best = store.bestScore(language.code)
        progressText.text = resources.getQuantityString(
            R.plurals.progress_summary,
            learned,
            learned,
            language.words.size,
            best
        )
    }
}
