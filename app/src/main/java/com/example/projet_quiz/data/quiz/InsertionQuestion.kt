package com.example.projet_quiz.data.quiz

data class InsertionQuestion(
    val text: String,
    val baseItems: List<String>,   // liste affichée (sans l’item à insérer)
    val itemToInsert: String,      // pays OU capitale à insérer
    val correctPosition: Int,      // position correcte dans la liste finale (0..finalSize-1)
    val finalSize: Int             // nombre total après insertion
)
