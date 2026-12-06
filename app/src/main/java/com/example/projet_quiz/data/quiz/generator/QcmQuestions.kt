package com.example.projet_quiz.data.quiz.generator

import com.example.projet_quiz.data.quiz.QcmQuestion
import kotlin.math.abs
import kotlin.random.Random

internal suspend fun QuestionGenerator.qcmPopulation(difficulty: Int): QcmQuestion {
    return when (Random.nextInt(4)) {

        // (0) Pays le plus peuplé
        0 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, QCM_OPTIONS)
            require(countries.size >= QCM_OPTIONS) { "Pas assez de pays pour un QCM population" }

            val correct = countries.maxByOrNull { it.population }!!
            val options = countries.map { it.name }.shuffled()

            QcmQuestion(
                text = "Quel pays a la population la plus élevée ?",
                options = options,
                correctIndex = options.indexOf(correct.name)
            )
        }

        // (1) Pays le moins peuplé
        1 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, QCM_OPTIONS)
            require(countries.size >= QCM_OPTIONS) { "Pas assez de pays pour un QCM population" }

            val correct = countries.minByOrNull { it.population }!!
            val options = countries.map { it.name }.shuffled()

            QcmQuestion(
                text = "Quel pays a la population la plus faible ?",
                options = options,
                correctIndex = options.indexOf(correct.name)
            )
        }

        // (2) Plus proche de X habitants
        2 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, QCM_OPTIONS)
            require(countries.size >= QCM_OPTIONS) { "Pas assez de pays pour QCM 'plus proche de X'" }

            val target = countries.random()
            val x = (target.population.toDouble() * (1.0 + Random.nextDouble(-0.08, 0.08))).toLong()

            val correct = countries.minByOrNull { abs(it.population - x) }!!
            val options = countries.map { it.name }.shuffled()

            QcmQuestion(
                text = "Quel pays a une population la plus proche de ${formatIntSpaces(x)} habitants ?",
                options = options,
                correctIndex = options.indexOf(correct.name)
            )
        }

        // (3) Vrai / Faux comparaison
        else -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_QCM_COMPARE)
            require(countries.size >= 2) { "Pas assez de pays pour Vrai/Faux population" }

            val picked = countries.shuffled().distinctBy { it.name }.take(2)
            require(picked.size == 2) { "Pas assez de pays distincts pour Vrai/Faux population" }

            val a = picked[0]
            val b = picked[1]

            QcmQuestion(
                text = "Vrai ou faux : ${a.name} a une population plus élevée que ${b.name} ?",
                options = listOf("Vrai", "Faux"),
                correctIndex = if (a.population > b.population) 0 else 1
            )
        }
    }
}

internal suspend fun QuestionGenerator.qcmSuperficie(difficulty: Int): QcmQuestion {
    return when (Random.nextInt(4)) {

        // (0) Plus grande superficie
        0 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, QCM_OPTIONS)
            require(countries.size >= QCM_OPTIONS) { "Pas assez de pays pour QCM superficie" }

            val correct = countries.maxByOrNull { it.areaKm2 }!!
            val options = countries.map { it.name }.shuffled()

            QcmQuestion(
                text = "Quel pays a la plus grande superficie ?",
                options = options,
                correctIndex = options.indexOf(correct.name)
            )
        }

        // (1) Plus petite superficie
        1 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, QCM_OPTIONS)
            require(countries.size >= QCM_OPTIONS) { "Pas assez de pays pour QCM superficie" }

            val correct = countries.minByOrNull { it.areaKm2 }!!
            val options = countries.map { it.name }.shuffled()

            QcmQuestion(
                text = "Quel pays a la plus petite superficie ?",
                options = options,
                correctIndex = options.indexOf(correct.name)
            )
        }

        // (2) Vrai / Faux comparaison
        2 -> {
            val countries = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_QCM_COMPARE)
            require(countries.size >= 2) { "Pas assez de pays pour Vrai/Faux superficie" }

            val picked = countries.shuffled().distinctBy { it.name }.take(2)
            require(picked.size == 2) { "Pas assez de pays distincts pour Vrai/Faux superficie" }

            val a = picked[0]
            val b = picked[1]

            QcmQuestion(
                text = "Vrai ou faux : ${a.name} est plus vaste que ${b.name} ?",
                options = listOf("Vrai", "Faux"),
                correctIndex = if (a.areaKm2 > b.areaKm2) 0 else 1
            )
        }

        // (3) Ordre de grandeur
        else -> {
            val c = countryDao.getRandomCountryByDifficulty(difficulty)

            val options = listOf(
                "≈ 10 000 km²",
                "≈ 100 000 km²",
                "≈ 1 000 000 km²",
                "≈ 10 000 000 km²"
            )

            val correctIndex = when {
                c.areaKm2 < 50_000 -> 0
                c.areaKm2 < 500_000 -> 1
                c.areaKm2 < 5_000_000 -> 2
                else -> 3
            }

            QcmQuestion(
                text = "À quel ordre de grandeur correspond la superficie de ${c.name} ?",
                options = options,
                correctIndex = correctIndex
            )
        }
    }
}

internal suspend fun QuestionGenerator.qcmCapitale(difficulty: Int): QcmQuestion {
    return when (Random.nextInt(5)) {

        // (0) Capitale la plus peuplée
        0 -> {
            val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_CAPITALE_LARGE)
                .filter { it.capitalPopulation != null }

            require(pool.size >= QCM_OPTIONS) {
                "Pas assez de pays avec capitalPopulation pour QCM capitale (diff=$difficulty)"
            }

            val chosen = pool.shuffled().distinctBy { it.name }.take(QCM_OPTIONS)
            require(chosen.size >= QCM_OPTIONS)

            val correct = chosen.maxByOrNull { it.capitalPopulation ?: 0L }!!
            val options = chosen.map { it.capital }.shuffled()

            QcmQuestion(
                text = "Quelle capitale est la plus peuplée ?",
                options = options,
                correctIndex = options.indexOf(correct.capital)
            )
        }

        // (1) Capitale de X ?
        1 -> {
            val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_CAPITALE_STANDARD)
            require(pool.size >= QCM_OPTIONS)

            val chosen = pool.shuffled().distinctBy { it.name }.take(QCM_OPTIONS)
            require(chosen.size >= QCM_OPTIONS)

            val correctCountry = chosen.random()
            val options = chosen.map { it.capital }.shuffled()

            QcmQuestion(
                text = "Quelle est la capitale de ${correctCountry.name} ?",
                options = options,
                correctIndex = options.indexOf(correctCountry.capital)
            )
        }

        // (2) Pays de la capitale Y ?
        2 -> {
            val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_CAPITALE_STANDARD)
            require(pool.size >= QCM_OPTIONS)

            val chosen = pool.shuffled().distinctBy { it.name }.take(QCM_OPTIONS)
            require(chosen.size >= QCM_OPTIONS)

            val correctCountry = chosen.random()
            val options = chosen.map { it.name }.shuffled()

            QcmQuestion(
                text = "À quel pays appartient la capitale ${correctCountry.capital} ?",
                options = options,
                correctIndex = options.indexOf(correctCountry.name)
            )
        }

        // (3) Capitale la plus étendue
        3 -> {
            val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_CAPITALE_AREA)
                .filter { it.capitalAreaKm2 != null }

            require(pool.size >= QCM_OPTIONS) {
                "Pas assez de pays avec capitalAreaKm2 pour QCM capitale superficie (diff=$difficulty)"
            }

            val chosen = pool.shuffled().distinctBy { it.name }.take(QCM_OPTIONS)
            require(chosen.size >= QCM_OPTIONS)

            val correct = chosen.maxByOrNull { it.capitalAreaKm2 ?: 0.0 }!!
            val options = chosen.map { it.capital }.shuffled()

            QcmQuestion(
                text = "Quelle est la capitale la plus étendue (en km²) ?",
                options = options,
                correctIndex = options.indexOf(correct.capital)
            )
        }

        // (4) V/F capitale ↔ pays
        else -> {
            val pool = countryDao.getRandomCountriesByDifficulty(difficulty, 12)
            require(pool.size >= 2)

            val correctCountry = pool.random()
            val makeTrue = Random.nextBoolean()

            val shownCapital = if (makeTrue) {
                correctCountry.capital
            } else {
                pool
                    .filter { it.id != correctCountry.id && it.capital != correctCountry.capital }
                    .randomOrNull()
                    ?.capital
                    ?: pool.first { it.id != correctCountry.id }.capital
            }

            QcmQuestion(
                text = "Vrai ou faux : $shownCapital est la capitale de ${correctCountry.name} ?",
                options = listOf("Vrai", "Faux"),
                correctIndex = if (makeTrue) 0 else 1
            )
        }
    }
}
