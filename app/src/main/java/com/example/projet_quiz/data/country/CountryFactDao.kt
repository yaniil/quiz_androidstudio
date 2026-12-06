package com.example.projet_quiz.data.country

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CountryFactDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(countries: List<CountryFactEntity>)

    @Query("SELECT COUNT(*) FROM country_facts")
    suspend fun getCount(): Int

    // Pays totalement aléatoires (tous niveaux confondus)
    @Query("SELECT * FROM country_facts ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomCountries(limit: Int): List<CountryFactEntity>

    // Un pays aléatoire pour une difficulté donnée (1, 2, 3)
    @Query("SELECT * FROM country_facts WHERE difficulty = :difficulty ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomCountryByDifficulty(difficulty: Int): CountryFactEntity

    // Compter le nombre de pays dans un continent (pour questions de précision "continent")

    // plusieurs pays d'une même difficulté
    @Query("SELECT * FROM country_facts WHERE difficulty = :difficulty ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomCountriesByDifficulty(
        difficulty: Int,
        limit: Int
    ): List<CountryFactEntity>


}