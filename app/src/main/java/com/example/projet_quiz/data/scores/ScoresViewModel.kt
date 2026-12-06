package com.example.projet_quiz.data.scores

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.projet_quiz.data.AppDatabase
import com.example.projet_quiz.data.quiz.QuizRepository
import kotlinx.coroutines.launch

class ScoresViewModel(
    application: Application,
    initialTheme: String,
    initialDifficulty: Int
) : AndroidViewModel(application) {

    private val repository = QuizRepository(AppDatabase.getInstance(application))

    private val allowedThemes = setOf("capitale", "population", "superficie")

    private fun sanitizeTheme(t: String): String =
        if (t in allowedThemes) t else "capitale"

    private fun sanitizeDifficulty(d: Int): Int =
        d.coerceIn(1, 3)

    var theme by mutableStateOf(sanitizeTheme(initialTheme))
        private set

    var difficulty by mutableStateOf(sanitizeDifficulty(initialDifficulty))
        private set

    var scores by mutableStateOf<List<ScoreEntity>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        loadScores()
    }

    fun onThemeChange(newTheme: String) {
        theme = sanitizeTheme(newTheme)
        loadScores()
    }

    fun onDifficultyChange(newDifficulty: Int) {
        difficulty = sanitizeDifficulty(newDifficulty)
        loadScores()
    }

    private fun loadScores() {
        viewModelScope.launch {
            isLoading = true
            scores = repository.getBestScoresFor(theme, difficulty, limit = 20)
            isLoading = false
        }
    }
}

class ScoresViewModelFactory(
    private val application: Application,
    private val initialTheme: String,
    private val initialDifficulty: Int
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ScoresViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ScoresViewModel(
                application = application,
                initialTheme = initialTheme,
                initialDifficulty = initialDifficulty
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
