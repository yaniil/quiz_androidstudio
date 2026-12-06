package com.example.projet_quiz.data.quiz.generator

import com.example.projet_quiz.data.country.CountryFactDao
import com.example.projet_quiz.data.quiz.InsertionQuestion
import com.example.projet_quiz.data.quiz.PrecisionQuestion
import com.example.projet_quiz.data.quiz.QcmQuestion
import com.example.projet_quiz.data.quiz.SortQuestion

class QuestionGenerator(
    internal val countryDao: CountryFactDao
) {
    // 1) Questions de précision
    suspend fun generatePrecisionQuestion(theme: String, difficulty: Int): PrecisionQuestion =
        when (theme) {
            "population" -> precisionPopulation(difficulty)
            "superficie" -> precisionSuperficie(difficulty)
            "capitale" -> precisionCapitale(difficulty)
            else -> error("Thème précision non supporté : $theme")
        }

    // 2) Questions QCM
    suspend fun generateQcmQuestion(theme: String, difficulty: Int): QcmQuestion =
        when (theme) {
            "population" -> qcmPopulation(difficulty)
            "superficie" -> qcmSuperficie(difficulty)
            "capitale" -> qcmCapitale(difficulty)
            else -> error("Thème QCM non supporté : $theme")
        }

    // 3) Questions d'insertion
    suspend fun generateInsertionQuestion(theme: String, difficulty: Int): InsertionQuestion =
        insertionQuestion(theme, difficulty)

    // 4) Questions de tri (classique)
    suspend fun generateSortQuestion(theme: String, difficulty: Int): SortQuestion =
        sortQuestion(theme, difficulty)

    //  5) Tri dynamique (3 items)
    suspend fun generateDynamicSortQuestion(theme: String, difficulty: Int): SortQuestion =
        dynamicSortQuestion(theme, difficulty)
}
