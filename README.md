# ನಲ್ಲ ನುಡಿ (Nalla Nudi)

A Kannada-English Bridge Dictionary for Technical Terms, designed to help
Kannada-medium rural students transition confidently into English-based
higher education.

---

## About the App

Nalla Nudi is an offline Android dictionary application that provides
clear Kannada explanations, phonetic pronunciation guides, and real-world
examples for English technical terms across Science, Mathematics, and
Commerce subjects.

---

## Features

- Instant Term Search (under 200ms, fully offline)
- Subject Filters — Science, Math, Commerce
- Kannada Explanation + Real-world Example for every term
- English Pronunciation Guide (Text-To-Speech)
- Word of the Day
- My List — Save difficult words for revision
- Flashcard Mode — Flip-card style revision system

---

## Tech Stack

| Technology | Usage |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | UI framework |
| Room Database | Local offline storage |
| Android TTS | English pronunciation |
| MVVM Architecture | App architecture pattern |
| KSP | Annotation processing |
| Navigation Compose | Screen navigation |

---

## Project Structure
## Project Structure

```
NallaNudi/
│
├── app/src/main/java/com/nallanudi/app/
│   │
│   ├── data/
│   │   ├── db/
│   │   │   ├── NallaNudiDatabase.kt
│   │   │   └── TermDao.kt
│   │   ├── model/
│   │   │   └── Term.kt
│   │   └── repository/
│   │       └── TermRepository.kt
│   │
│   ├── ui/
│   │   ├── components/
│   │   │   └── Components.kt
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt
│   │   │   ├── MyListScreen.kt
│   │   │   ├── TermDetailScreen.kt
│   │   │   └── Navigation.kt
│   │   └── theme/
│   │       └── Theme.kt
│   │
│   ├── viewmodel/
│   │   └── MainViewModel.kt
│   │
│   └── MainActivity.kt
│
└── app/src/main/res/
    ├── drawable/
    ├── mipmap-hdpi/
    ├── mipmap-mdpi/
    ├── mipmap-xhdpi/
    ├── mipmap-xxhdpi/
    ├── mipmap-xxxhdpi/
    └── values/
```
---

## Requirements

- Android 7.0 (API 24) and above
- No internet connection required
- No account or login needed

---

## Purpose

Built as part of an internship project to address the language barrier
faced by Kannada-medium students entering STEM higher education.
Nalla Nudi uses the mother tongue as a ladder to learn global languages.

---

## Developer
By Allen Felix A

Developed during internship period using Android Studio, Kotlin,
and Jetpack Compose.
