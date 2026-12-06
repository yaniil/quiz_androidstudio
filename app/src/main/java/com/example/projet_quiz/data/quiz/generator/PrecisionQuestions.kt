package com.example.projet_quiz.data.quiz.generator

import com.example.projet_quiz.data.quiz.PrecisionQuestion
import com.example.projet_quiz.data.quiz.generator.QuestionGenerator
import kotlin.math.round
import kotlin.random.Random

internal suspend fun QuestionGenerator.precisionPopulation(difficulty: Int): PrecisionQuestion {
    val c = countryDao.getRandomCountryByDifficulty(difficulty)

    return when (Random.nextInt(2)) {
        0 -> PrecisionQuestion(
            text = "Quelle est la population de ${c.name} ?",
            correctValue = c.population.toDouble()
        )
        else -> {
            val density = c.population.toDouble() / c.areaKm2.coerceAtLeast(1.0)
            PrecisionQuestion(
                text = "Quelle est la densité de population de ${c.name} (hab./km²) ?",
                correctValue = density
            )
        }
    }
}

internal suspend fun QuestionGenerator.precisionSuperficie(difficulty: Int): PrecisionQuestion {
    val c = countryDao.getRandomCountryByDifficulty(difficulty)

    return when (Random.nextInt(2)) {
        0 -> PrecisionQuestion(
            text = "Quelle est la superficie de ${c.name} (en km²) ?",
            correctValue = c.areaKm2
        )
        else -> {
            val roundedToMillion =
                (round(c.areaKm2 / 1_000_000.0) * 1_000_000.0).coerceAtLeast(1_000_000.0)

            PrecisionQuestion(
                text = "Quelle est la superficie de ${c.name} (arrondie au million de km² près) ?",
                correctValue = roundedToMillion
            )
        }
    }
}

internal suspend fun QuestionGenerator.precisionCapitale(difficulty: Int): PrecisionQuestion {
    val pool = countryDao
        .getRandomCountriesByDifficulty(difficulty, POOL_PRECISION_CAPITALE)
        .filter { it.capitalAreaKm2 != null }

    require(pool.isNotEmpty()) { "Aucune capitale avec superficie disponible" }

    val c = pool.random()
    return PrecisionQuestion(
        text = "Quelle est la superficie de la capitale ${c.capital} (en km²) ?",
        correctValue = c.capitalAreaKm2!!
    )
}
