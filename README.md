# LanguagesAppForAndroid

LinguaStep is a native Android language-learning app built with Kotlin. It includes vocabulary lessons, multiple-choice quizzes, and locally saved progress for Spanish, French, German, and Italian.

## Features

- Choose a language from the home screen
- Review six vocabulary words per language with examples
- Mark words as learned
- Take a five-question multiple-choice quiz
- Save learned words and best quiz scores with SharedPreferences
- Reset progress for the selected language

## Technology

- Kotlin
- Android SDK 35, minimum SDK 23
- Gradle 8.9 and Android Gradle Plugin 8.7.3
- Platform Android widgets and XML layouts
- JUnit 4 for local unit tests

## Build

Install JDK 17 and Android SDK 35, then run:

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Tests

The unit tests cover catalog integrity, quiz generation, deterministic quiz creation, answer validation, and question-count limits:

```bash
./gradlew testDebugUnitTest
```
