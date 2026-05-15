package com.nallanudi.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Subject(val displayName: String, val kannadaName: String) {
    ALL("All", "ಎಲ್ಲಾ"),
    SCIENCE("Science", "ವಿಜ್ಞಾನ"),
    MATH("Math", "ಗಣಿತ"),
    COMMERCE("Commerce", "ವಾಣಿಜ್ಯ")
}

@Entity(tableName = "terms")
data class Term(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val englishWord: String,
    val kannadaWord: String,
    val kannadaExplanation: String,
    val example: String,
    val subject: String,
    val phonetic: String = "",
    val isSaved: Boolean = false
)
