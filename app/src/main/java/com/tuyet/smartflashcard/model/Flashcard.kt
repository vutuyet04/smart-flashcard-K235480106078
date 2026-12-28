package com.tuyet.smartflashcard.model

data class Flashcard(
    val id: String,
    val englishWord: String,
    val phonetic: String,
    val meaningVi: String,
    val example: String,
    val topic: String,
    var isMastered: Boolean = false
)
