package com.example.projet_quiz.data.quiz

import com.example.projet_quiz.data.AppDatabase
import com.example.projet_quiz.data.country.CountryPrepopulateData
import com.example.projet_quiz.data.quiz.generator.QuestionGenerator
import com.example.projet_quiz.data.scores.ScoreEntity

class QuizRepository(private val db: AppDatabase) {

    private val scoreDao = db.scoreDao()
    private val countryDao = db.countryFactDao()

    private val questionGenerator = QuestionGenerator(countryDao)

    suspend fun ensureCountriesPrepopulated() {
        if (countryDao.getCount() == 0) {
            countryDao.insertAll(CountryPrepopulateData.demoCountries)
        }
    }

    suspend fun generatePrecisionQuestion(theme: String, difficulty: Int): PrecisionQuestion {
        return questionGenerator.generatePrecisionQuestion(theme, difficulty)
    }

    suspend fun generateQcmQuestion(theme: String, difficulty: Int): QcmQuestion {
        return questionGenerator.generateQcmQuestion(theme, difficulty)
    }

    suspend fun generateInsertionQuestion(theme: String, difficulty: Int): InsertionQuestion {
        return questionGenerator.generateInsertionQuestion(theme, difficulty)
    }

    suspend fun generateSortQuestion(theme: String, difficulty: Int): SortQuestion =
        questionGenerator.generateSortQuestion(theme, difficulty)

    //  tri dynamique
    suspend fun generateDynamicSortQuestion(theme: String, difficulty: Int): SortQuestion =
        questionGenerator.generateDynamicSortQuestion(theme, difficulty)

    suspend fun saveScore(
        playerName: String,
        score: Int,
        theme: String,
        difficulty: Int
    ) {
        val entity = ScoreEntity(
            playerName = playerName,
            score = score,
            timestamp = System.currentTimeMillis(),
            theme = theme,
            difficulty = difficulty
        )
        scoreDao.insert(entity)
    }

    suspend fun getBestScoresFor(
        theme: String,
        difficulty: Int,
        limit: Int = 20
    ): List<ScoreEntity> {
        return scoreDao.getBestScoresFor(theme, difficulty, limit)
    }
}
