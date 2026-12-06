package com.example.projet_quiz.data.quiz.generator

import com.example.projet_quiz.data.country.CountryFactEntity
import com.example.projet_quiz.data.quiz.InsertionQuestion
import com.example.projet_quiz.data.quiz.SortQuestion
import kotlin.random.Random

private const val DYNAMIC_SORT_SIZE = 4

internal suspend fun QuestionGenerator.insertionQuestion(theme: String, difficulty: Int): InsertionQuestion {
    val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_INSERTION)
    val capitaleMode = if (theme == "capitale") Random.nextInt(2) else -1

    val sorted: List<CountryFactEntity> = when (theme) {
        "population" -> pool.sortedBy { it.population }
        "superficie" -> pool.sortedBy { it.areaKm2 }
        "capitale" -> {
            if (capitaleMode == 0) {
                pool.filter { it.capitalPopulation != null }.sortedBy { it.capitalPopulation ?: 0L }
            } else {
                pool.filter { it.capitalAreaKm2 != null }.sortedBy { it.capitalAreaKm2 ?: 0.0 }
            }
        }
        else -> error("Thème insertion non supporté : $theme")
    }

    require(sorted.size >= INSERTION_FINAL_SIZE) {
        "Pas assez d’éléments valides pour insertion (theme=$theme, diff=$difficulty)"
    }

    val finalList = sorted.take(INSERTION_FINAL_SIZE)
    val correctPosition = Random.nextInt(INSERTION_FINAL_SIZE)

    val toInsert = finalList[correctPosition]
    val base = finalList.toMutableList().apply { removeAt(correctPosition) }

    val isCapitale = theme == "capitale"
    val baseItems = if (isCapitale) base.map { it.capital } else base.map { it.name }
    val itemToInsert = if (isCapitale) toInsert.capital else toInsert.name

    val text = when (theme) {
        "population" -> "Insérez \"$itemToInsert\" dans cette liste triée par population croissante :"
        "superficie" -> "Insérez \"$itemToInsert\" dans cette liste triée par superficie croissante :"
        "capitale" ->
            if (capitaleMode == 0)
                "Insérez \"$itemToInsert\" dans cette liste triée par population croissante des capitales :"
            else
                "Insérez \"$itemToInsert\" dans cette liste triée par superficie croissante des capitales :"
        else -> "Insérez \"$itemToInsert\" dans la liste triée :"
    }

    return InsertionQuestion(
        text = text,
        baseItems = baseItems,
        itemToInsert = itemToInsert,
        correctPosition = correctPosition,
        finalSize = INSERTION_FINAL_SIZE
    )
}

internal suspend fun QuestionGenerator.sortQuestion(theme: String, difficulty: Int): SortQuestion {
    val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_SORT)
    require(pool.size >= QCM_OPTIONS) { "Pas assez de pays pour un tri" }

    val capitaleMode = if (theme == "capitale") Random.nextInt(2) else -1

    val selected = when (theme) {
        "population" -> pool.shuffled().take(QCM_OPTIONS)
        "superficie" -> pool.shuffled().take(QCM_OPTIONS)
        "capitale" -> {
            val filtered = if (capitaleMode == 0) pool.filter { it.capitalPopulation != null }
            else pool.filter { it.capitalAreaKm2 != null }
            filtered.shuffled().take(QCM_OPTIONS)
        }
        else -> error("Thème tri non supporté : $theme")
    }

    require(selected.size >= QCM_OPTIONS) { "Pas assez d’éléments valides pour tri (theme=$theme)" }

    val text = when (theme) {
        "population" -> "Trie ces pays par population croissante (du moins peuplé au plus peuplé) :"
        "superficie" -> "Trie ces pays par superficie croissante (du plus petit au plus grand) :"
        "capitale" ->
            if (capitaleMode == 0) "Trie ces capitales par population croissante :"
            else "Trie ces capitales par superficie croissante (en km²) :"
        else -> error("Thème tri non supporté : $theme")
    }

    val metric: (CountryFactEntity) -> Double = when (theme) {
        "superficie" -> { c -> c.areaKm2 }
        "capitale" ->
            if (capitaleMode == 0) { c -> (c.capitalPopulation ?: c.population).toDouble() }
            else { c -> c.capitalAreaKm2 ?: 0.0 }
        else -> { c -> c.population.toDouble() }
    }

    val items = if (theme == "capitale") selected.map { it.capital } else selected.map { it.name }
    val correctOrder = selected.sortedBy { metric(it) }.map { s -> selected.indexOf(s) }

    return SortQuestion(
        text = text,
        items = items,
        correctOrder = correctOrder
    )
}

/**
 *  TRI DYNAMIQUE
 */
internal suspend fun QuestionGenerator.dynamicSortQuestion(theme: String, difficulty: Int): SortQuestion {
    val pool = countryDao.getRandomCountriesByDifficulty(difficulty, POOL_SORT)
    require(pool.isNotEmpty()) { "Pas assez de pays pour un tri dynamique" }

    val capitaleMode = if (theme == "capitale") Random.nextInt(2) else -1

    val selected = when (theme) {
        "population" -> pool.shuffled().distinctBy { it.name }.take(DYNAMIC_SORT_SIZE)
        "superficie" -> pool.shuffled().distinctBy { it.name }.take(DYNAMIC_SORT_SIZE)
        "capitale" -> {
            val filtered = if (capitaleMode == 0) pool.filter { it.capitalPopulation != null }
            else pool.filter { it.capitalAreaKm2 != null }
            filtered.shuffled().distinctBy { it.name }.take(DYNAMIC_SORT_SIZE)
        }
        else -> error("Thème tri dynamique non supporté : $theme")
    }

    require(selected.size >= DYNAMIC_SORT_SIZE) {
        "Pas assez d’éléments valides pour tri dynamique (theme=$theme)"
    }

    val text = when (theme) {
        "population" -> "Tri dynamique : insère chaque pays au bon endroit (population croissante) :"
        "superficie" -> "Tri dynamique : insère chaque pays au bon endroit (superficie croissante) :"
        "capitale" ->
            if (capitaleMode == 0) "Tri dynamique : insère chaque capitale au bon endroit (population croissante) :"
            else "Tri dynamique : insère chaque capitale au bon endroit (superficie croissante) :"
        else -> error("Thème tri dynamique non supporté : $theme")
    }

    val metric: (CountryFactEntity) -> Double = when (theme) {
        "superficie" -> { c -> c.areaKm2 }
        "capitale" ->
            if (capitaleMode == 0) { c -> (c.capitalPopulation ?: c.population).toDouble() }
            else { c -> c.capitalAreaKm2 ?: 0.0 }
        else -> { c -> c.population.toDouble() }
    }

    val items = if (theme == "capitale") selected.map { it.capital } else selected.map { it.name }
    val correctOrder = selected.sortedBy { metric(it) }.map { s -> selected.indexOf(s) }

    return SortQuestion(
        text = text,
        items = items,
        correctOrder = correctOrder
    )
}
