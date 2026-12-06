package com.example.projet_quiz.data.scores

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projet_quiz.data.scores.ScoreEntity

@Dao
interface ScoreDao {

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insert(score: ScoreEntity)

    // (Optionnel) meilleur scores tous confondus
    @Query("""
        SELECT * FROM scores
        ORDER BY score DESC, timestamp ASC
        LIMIT :limit
    """)
    suspend fun getBestScores(limit: Int = 20): List<ScoreEntity>

    //  Meilleurs scores pour un thème + une difficulté
    @Query("""
        SELECT * FROM scores
        WHERE theme = :theme AND difficulty = :difficulty
        ORDER BY score DESC, timestamp ASC
        LIMIT :limit
    """)
    suspend fun getBestScoresFor(
        theme: String,
        difficulty: Int,
        limit: Int = 20
    ): List<ScoreEntity>
}