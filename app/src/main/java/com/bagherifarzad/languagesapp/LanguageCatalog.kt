package com.bagherifarzad.languagesapp

data class Word(
    val id: String,
    val english: String,
    val translated: String,
    val example: String,
    val exampleEnglish: String
)

data class Language(
    val code: String,
    val name: String,
    val words: List<Word>
)

object LanguageCatalog {
    val languages: List<Language> = listOf(
        Language(
            code = "es",
            name = "Spanish",
            words = listOf(
                Word("es_hello", "Hello", "Hola", "Hola, ¿cómo estás?", "Hello, how are you?"),
                Word("es_goodbye", "Goodbye", "Adiós", "Adiós, hasta mañana.", "Goodbye, see you tomorrow."),
                Word("es_thank_you", "Thank you", "Gracias", "Gracias por tu ayuda.", "Thank you for your help."),
                Word("es_yes", "Yes", "Sí", "Sí, me gusta.", "Yes, I like it."),
                Word("es_no", "No", "No", "No, gracias.", "No, thank you."),
                Word("es_friend", "Friend", "Amigo", "Mi amigo es simpático.", "My friend is kind.")
            )
        ),
        Language(
            code = "fr",
            name = "French",
            words = listOf(
                Word("fr_hello", "Hello", "Bonjour", "Bonjour, comment allez-vous ?", "Hello, how are you?"),
                Word("fr_goodbye", "Goodbye", "Au revoir", "Au revoir, à demain.", "Goodbye, see you tomorrow."),
                Word("fr_thank_you", "Thank you", "Merci", "Merci pour ton aide.", "Thank you for your help."),
                Word("fr_yes", "Yes", "Oui", "Oui, j’aime ça.", "Yes, I like it."),
                Word("fr_no", "No", "Non", "Non, merci.", "No, thank you."),
                Word("fr_friend", "Friend", "Ami", "Mon ami est gentil.", "My friend is kind.")
            )
        ),
        Language(
            code = "de",
            name = "German",
            words = listOf(
                Word("de_hello", "Hello", "Hallo", "Hallo, wie geht es dir?", "Hello, how are you?"),
                Word("de_goodbye", "Goodbye", "Tschüss", "Tschüss, bis morgen.", "Bye, see you tomorrow."),
                Word("de_thank_you", "Thank you", "Danke", "Danke für deine Hilfe.", "Thank you for your help."),
                Word("de_yes", "Yes", "Ja", "Ja, das gefällt mir.", "Yes, I like that."),
                Word("de_no", "No", "Nein", "Nein, danke.", "No, thank you."),
                Word("de_friend", "Friend", "Freund", "Mein Freund ist nett.", "My friend is kind.")
            )
        ),
        Language(
            code = "it",
            name = "Italian",
            words = listOf(
                Word("it_hello", "Hello", "Ciao", "Ciao, come stai?", "Hi, how are you?"),
                Word("it_goodbye", "Goodbye", "Arrivederci", "Arrivederci, a domani.", "Goodbye, see you tomorrow."),
                Word("it_thank_you", "Thank you", "Grazie", "Grazie per il tuo aiuto.", "Thank you for your help."),
                Word("it_yes", "Yes", "Sì", "Sì, mi piace.", "Yes, I like it."),
                Word("it_no", "No", "No", "No, grazie.", "No, thank you."),
                Word("it_friend", "Friend", "Amico", "Il mio amico è gentile.", "My friend is kind.")
            )
        )
    )

    fun byCode(code: String): Language = languages.firstOrNull { it.code == code } ?: languages.first()
}
