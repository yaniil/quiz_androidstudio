package com.example.projet_quiz.data.quiz

data class SortQuestion(
    val text: String,
    val items: List<String>,      // Nom des pays ou capitales à trier
    val correctOrder: List<Int>   // indices dans items qui donnent le bon ordre
)