package com.example.projet_quiz.data.quiz


data class QcmQuestion(
    val text: String,
    val options: List<String>,   // 4 propositions
    val correctIndex: Int        // index dans options (0..3)
)