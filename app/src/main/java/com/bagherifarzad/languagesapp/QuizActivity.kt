package com.bagherifarzad.languagesapp

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast

class QuizActivity : Activity() {
    private lateinit var store: ProgressStore
    private lateinit var language: Language
    private lateinit var questions: List<QuizQuestion>
    private lateinit var quizTitle: TextView
    private lateinit var questionProgressText: TextView
    private lateinit var questionText: TextView
    private lateinit var optionsGroup: RadioGroup
    private lateinit var optionButtons: List<RadioButton>
    private lateinit var feedbackText: TextView
    private lateinit var checkButton: Button
    private lateinit var nextButton: Button

    private var currentIndex = 0
    private var score = 0
    private var answered = false
    private var finished = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        store = ProgressStore(this)
        language = LanguageCatalog.byCode(
            intent.getStringExtra(EXTRA_LANGUAGE_CODE) ?: LanguageCatalog.languages.first().code
        )
        questions = QuizFactory.create(language)

        quizTitle = findViewById(R.id.quizTitle)
        questionProgressText = findViewById(R.id.questionProgressText)
        questionText = findViewById(R.id.questionText)
        optionsGroup = findViewById(R.id.optionsGroup)
        optionButtons = listOf(
            findViewById(R.id.option0),
            findViewById(R.id.option1),
            findViewById(R.id.option2),
            findViewById(R.id.option3)
        )
        feedbackText = findViewById(R.id.feedbackText)
        checkButton = findViewById(R.id.checkButton)
        nextButton = findViewById(R.id.nextButton)

        quizTitle.text = getString(R.string.quiz_title, language.name)
        checkButton.setOnClickListener { checkAnswer() }
        nextButton.setOnClickListener { advance() }
        showQuestion()
    }

    private fun showQuestion() {
        val question = questions[currentIndex]
        answered = false

        questionProgressText.text = getString(
            R.string.question_progress,
            currentIndex + 1,
            questions.size
        )
        questionText.text = getString(
            R.string.quiz_question_prompt,
            question.word.english,
            language.name
        )
        feedbackText.text = ""
        optionsGroup.visibility = View.VISIBLE
        optionsGroup.clearCheck()
        optionButtons.forEachIndexed { index, button ->
            button.text = question.options[index]
            button.isEnabled = true
        }
        checkButton.visibility = View.VISIBLE
        checkButton.isEnabled = true
        nextButton.text = if (currentIndex == questions.lastIndex) {
            getString(R.string.see_results)
        } else {
            getString(R.string.next_question)
        }
        nextButton.isEnabled = false
    }

    private fun checkAnswer() {
        if (answered || finished) {
            return
        }

        val selectedId = optionsGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, R.string.choose_answer, Toast.LENGTH_SHORT).show()
            return
        }

        val selected = optionsGroup.findViewById<RadioButton>(selectedId).text.toString()
        val question = questions[currentIndex]
        val correct = question.isCorrect(selected)
        answered = true

        if (correct) {
            score += 1
            feedbackText.text = getString(R.string.correct_answer)
        } else {
            feedbackText.text = getString(R.string.incorrect_answer, question.correctAnswer)
        }

        optionButtons.forEach { it.isEnabled = false }
        checkButton.isEnabled = false
        nextButton.isEnabled = true
    }

    private fun advance() {
        if (finished) {
            finish()
            return
        }
        if (!answered) {
            return
        }

        if (currentIndex < questions.lastIndex) {
            currentIndex += 1
            showQuestion()
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        finished = true
        val best = store.recordQuizScore(language.code, score, questions.size)

        questionProgressText.text = getString(R.string.quiz_complete)
        questionText.text = getString(R.string.your_score, score, questions.size)
        feedbackText.text = getString(R.string.best_score, best)
        optionsGroup.visibility = View.GONE
        checkButton.visibility = View.GONE
        nextButton.text = getString(R.string.back_to_home)
        nextButton.isEnabled = true
    }

    companion object {
        const val EXTRA_LANGUAGE_CODE = "com.bagherifarzad.languagesapp.extra.LANGUAGE_CODE"
    }
}
