package com.example.projet_quiz.ui.home

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.projet_quiz.data.settings.ModeManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val appContext = getApplication<Application>()

    var isPremium by mutableStateOf(false)
        private set

    var canPlay by mutableStateOf(true)
        private set

    var remainingMinutes by mutableStateOf(0L)
        private set

    var remainingSeconds by mutableStateOf(0L)
        private set

    init {
        startCooldownLoop()
    }

    private fun startCooldownLoop() {
        viewModelScope.launch {
            while (true) {
                isPremium = ModeManager.isPremium(appContext)

                if (isPremium) {
                    canPlay = true
                    remainingMinutes = 0
                    remainingSeconds = 0
                } else {
                    val nowCanPlay = ModeManager.canPlayNow(appContext)
                    val seconds = ModeManager.secondsUntilNextPlay(appContext)

                    canPlay = nowCanPlay
                    remainingMinutes = seconds / 60
                    remainingSeconds = seconds % 60
                }

                delay(1_000)
            }
        }
    }


    fun onPlayStarted() {

    }
}

// ---------- FACTORY ----------
class HomeViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
