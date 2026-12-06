package com.example.projet_quiz.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.projet_quiz.data.scores.ScoreDao
import com.example.projet_quiz.data.scores.ScoreEntity
import com.example.projet_quiz.data.country.CountryFactDao
import com.example.projet_quiz.data.country.CountryFactEntity

@Database(
    entities = [
        ScoreEntity::class,
        CountryFactEntity::class
    ],
    version = 15    ,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun scoreDao(): ScoreDao
    abstract fun countryFactDao(): CountryFactDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "quiz_db"
                )
                    .fallbackToDestructiveMigration()
                    .build().also { INSTANCE = it }
            }
    }
}