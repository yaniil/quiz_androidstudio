package com.example.projet_quiz.data.scores

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scores")
data class ScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val playerName: String,
    val score: Int,
    val timestamp: Long,
    val theme: String,      // "capitale", "population", "superficie", "continent"
    val difficulty: Int     // 1 = facile, 2 = moyen, 3 = difficile
)