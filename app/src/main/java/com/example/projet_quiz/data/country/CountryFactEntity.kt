package com.example.projet_quiz.data.country

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "country_facts")
data class CountryFactEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,               // "France"
    val capital: String,            // "Paris"
    val population: Long,           // population du pays
    val capitalPopulation: Long?,   // population de la capitale (nullable si pas encore remplie)
    val areaKm2: Double,            // superficie en km²
    val capitalAreaKm2: Double?,    // superficie de la capitale
    val continent: String,          // "Europe"

    val difficulty: Int             // 1 = facile, 2 = moyen, 3 = difficile
)