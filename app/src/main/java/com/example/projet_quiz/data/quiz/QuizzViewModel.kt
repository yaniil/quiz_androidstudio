package com.example.projet_quiz.data.quiz

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.projet_quiz.data.AppDatabase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.random.Random

class QuizViewModel(
    application: Application,
    private val theme: String,
    private val difficulty: Int
) : AndroidViewModel(application) {

    private val repository = QuizRepository(AppDatabase.getInstance(application))
    private var lastQuestionTypeIndex: Int? = null

    var currentQuestion: QuizQuestion? by mutableStateOf(null)
        private set

    var currentSortSelection by mutableStateOf<List<Int>>(emptyList())
        private set

    var dynamicSortSelection by mutableStateOf<List<Int>>(emptyList())
        private set
    var dynamicSortNextIndex by mutableIntStateOf(0)
        private set

    var userAnswerText by mutableStateOf("")
        private set

    var questionIndex by mutableIntStateOf(0)
        private set

    val totalQuestions: Int = 10

    val maxLives: Int = 3
    var livesLeft by mutableIntStateOf(maxLives)
        private set

    var lastQuestionPoints: Int? by mutableStateOf(null)
        private set

    var totalScore by mutableIntStateOf(0)
        private set

    var isFinished by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(true)
        private set

    var lastTrueValue: Double? by mutableStateOf(null)
        private set

    var playerName by mutableStateOf("")
        private set

    var isScoreSaved by mutableStateOf(false)
        private set

    // -------- TIMER --------
    private var timerJob: Job? = null
    var secondsLeft by mutableIntStateOf(0)
        private set

    private fun secondsForDifficulty(): Int = when (difficulty) {
        1 -> 20
        2 -> 15
        else -> 10
    }

    var showCorrection by mutableStateOf(false)
        private set

    var correctionTitle by mutableStateOf("")
        private set

    var correctionText by mutableStateOf("")
        private set

    // Quand true => on attend que l’utilisateur clique "Question suivante"
    var awaitingNext by mutableStateOf(false)
        private set

    private fun formatDouble(d: Double): String {
        val isInt = kotlin.math.abs(d - d.toLong().toDouble()) < 1e-9
        return if (isInt) d.toLong().toString()
        else String.format(Locale.US, "%.2f", d)
    }

    init {
        viewModelScope.launch {
            repository.ensureCountriesPrepopulated()
            loadNextQuestion()
        }
    }

    override fun onCleared() {
        timerJob?.cancel()
        super.onCleared()
    }

    private fun startTimerForQuestion() {
        timerJob?.cancel()
        secondsLeft = secondsForDifficulty()

        if (isFinished || isLoading) return

        timerJob = viewModelScope.launch {
            while (secondsLeft > 0 && !isFinished) {
                delay(1_000)
                // si on affiche la correction, on ne décrémente pas
                if (isLoading || isFinished || showCorrection || awaitingNext) return@launch
                secondsLeft -= 1
            }

            // Timeout => faux (et on attend le clic "suivant")
            if (!isFinished && !isLoading && !showCorrection && !awaitingNext && secondsLeft <= 0) {
                val q = currentQuestion as? QuizQuestion.Precision
                lastTrueValue = q?.data?.correctValue
                applyResult(0)
            }
        }
    }

    private suspend fun loadNextQuestion() {
        isLoading = true

        // stop timer
        timerJob?.cancel()
        secondsLeft = 0

        // reset feedback
        showCorrection = false
        awaitingNext = false
        correctionTitle = ""
        correctionText = ""

        lastQuestionPoints = null
        userAnswerText = ""
        lastTrueValue = null

        currentSortSelection = emptyList()
        dynamicSortSelection = emptyList()
        dynamicSortNextIndex = 0

        currentQuestion = try {
            var typeIndex: Int
            do {
                typeIndex = Random.nextInt(5)
            } while (lastQuestionTypeIndex != null && typeIndex == lastQuestionTypeIndex)

            lastQuestionTypeIndex = typeIndex

            when (typeIndex) {
                0 -> QuizQuestion.Precision(repository.generatePrecisionQuestion(theme, difficulty))
                1 -> QuizQuestion.Qcm(repository.generateQcmQuestion(theme, difficulty))
                2 -> QuizQuestion.Insertion(repository.generateInsertionQuestion(theme, difficulty))
                3 -> QuizQuestion.Sort(repository.generateSortQuestion(theme, difficulty))
                else -> QuizQuestion.DynamicSort(repository.generateDynamicSortQuestion(theme, difficulty))
            }
        } catch (_: Exception) {
            lastQuestionTypeIndex = 0
            QuizQuestion.Precision(repository.generatePrecisionQuestion(theme, difficulty))
        }

        // init tri dynamique
        val dyn = currentQuestion as? QuizQuestion.DynamicSort
        dyn?.let { q ->
            if (q.data.items.isNotEmpty()) {
                dynamicSortSelection = listOf(0)
                dynamicSortNextIndex = 1
            }
        }

        isLoading = false
        startTimerForQuestion()
    }

    private fun buildGoodAnswerText(): String {
        return when (val q = currentQuestion) {
            is QuizQuestion.Qcm -> {
                val good = q.data.options.getOrNull(q.data.correctIndex) ?: ""
                "Bonne réponse : $good"
            }
            is QuizQuestion.Precision -> "Valeur correcte : ${formatDouble(q.data.correctValue)}"
            is QuizQuestion.Insertion -> "Bonne position : ${q.data.correctPosition + 1}"
            is QuizQuestion.Sort -> "Bon ordre : " + q.data.correctOrder.joinToString(" → ") { idx ->
                q.data.items.getOrNull(idx) ?: "?"
            }
            is QuizQuestion.DynamicSort -> "Bon ordre : " + q.data.correctOrder.joinToString(" → ") { idx ->
                q.data.items.getOrNull(idx) ?: "?"
            }
            else -> ""
        }
    }

    private fun applyResult(points: Int) {
        timerJob?.cancel()
        secondsLeft = 0

        lastQuestionPoints = points
        totalScore += points

        val isCorrect = points > 0

        if (isCorrect) {
            // Bonne réponse, on enchaîne direct, pas d'affichage
            goNextOrFinish()
            return
        }

        // ❌ Mauvaise réponse
        livesLeft = (livesLeft - 1).coerceAtLeast(0)

        showCorrection = true
        awaitingNext = true
        correctionTitle = "❌ Mauvaise réponse"
        correctionText = buildGoodAnswerText() // on garde la bonne réponse

        if (livesLeft == 0) {
            isFinished = true
            isLoading = false
            awaitingNext = false
        }
    }



    /** appelé par le bouton "Question suivante" */
    fun nextQuestionManually() {
        if (!awaitingNext || isFinished) return
        awaitingNext = false
        showCorrection = false
        correctionTitle = ""
        correctionText = ""
        goNextOrFinish()
    }

    private fun goNextOrFinish() {
        if (questionIndex + 1 >= totalQuestions) {
            isFinished = true
            isLoading = false
            timerJob?.cancel()
            secondsLeft = 0
        } else {
            questionIndex++
            viewModelScope.launch { loadNextQuestion() }
        }
    }

    // ----------------- Actions UI -----------------

    fun onSortItemSelected(index: Int) {
        if (showCorrection || awaitingNext) return
        val q = currentQuestion as? QuizQuestion.Sort ?: return

        if (currentSortSelection.contains(index)) {
            currentSortSelection = currentSortSelection.filter { it != index }
            lastQuestionPoints = null
            return
        }

        val newSelection = currentSortSelection + index
        currentSortSelection = newSelection

        if (newSelection.size == q.data.items.size) {
            val pts = if (newSelection == q.data.correctOrder) 3 else 0
            applyResult(pts)
        }
    }

    fun answerDynamicSort(positionIndex: Int) {
        if (showCorrection || awaitingNext) return
        val q = currentQuestion as? QuizQuestion.DynamicSort ?: return
        val itemsSize = q.data.items.size

        val nextIndex = dynamicSortNextIndex
        if (nextIndex >= itemsSize) return

        val newOrder = dynamicSortSelection.toMutableList()
        val pos = positionIndex.coerceIn(0, newOrder.size)
        newOrder.add(pos, nextIndex)
        dynamicSortSelection = newOrder

        val newNextIndex = nextIndex + 1

        if (newNextIndex >= itemsSize) {
            val pts = if (dynamicSortSelection == q.data.correctOrder) 3 else 0
            applyResult(pts)
        } else {
            dynamicSortNextIndex = newNextIndex
        }
    }

    fun onUserAnswerChange(newValue: String) {
        if (showCorrection || awaitingNext) return
        userAnswerText = newValue
    }

    fun onPlayerNameChange(newName: String) {
        playerName = newName
    }

    fun validatePrecisionAnswer() {
        if (showCorrection || awaitingNext) return
        val q = currentQuestion as? QuizQuestion.Precision ?: return

        val trueValue = q.data.correctValue
        val userValue = userAnswerText
            .replace(" ", "")
            .replace(',', '.')
            .toDoubleOrNull()

        if (userValue == null) {
            lastTrueValue = trueValue
            applyResult(0)
            return
        }

        val diff = kotlin.math.abs(userValue - trueValue)
        val relativeError = diff / trueValue

        val pts = when {
            relativeError <= 0.05 -> 3
            relativeError <= 0.10 -> 2
            relativeError <= 0.20 -> 1
            else -> 0
        }

        lastTrueValue = trueValue
        applyResult(pts)
    }

    fun answerQcm(index: Int) {
        if (showCorrection || awaitingNext) return
        val q = currentQuestion as? QuizQuestion.Qcm ?: return
        val pts = if (index == q.data.correctIndex) 3 else 0
        lastTrueValue = null
        applyResult(pts)
    }

    fun answerInsertion(positionIndex: Int) {
        if (showCorrection || awaitingNext) return
        val q = currentQuestion as? QuizQuestion.Insertion ?: return
        val pts = if (positionIndex == q.data.correctPosition) 3 else 0
        lastTrueValue = null
        applyResult(pts)
    }

    fun saveScore() {
        if (!isFinished || isScoreSaved) return

        viewModelScope.launch {
            val nameToSave = if (playerName.isBlank()) "Anonyme" else playerName

            repository.saveScore(
                playerName = nameToSave,
                score = totalScore,
                theme = theme,
                difficulty = difficulty
            )

            isScoreSaved = true
        }
    }

    fun restart() {
        viewModelScope.launch {
            timerJob?.cancel()
            secondsLeft = 0

            lastQuestionTypeIndex = null
            questionIndex = 0
            totalScore = 0
            livesLeft = maxLives
            isFinished = false
            lastQuestionPoints = null
            lastTrueValue = null
            userAnswerText = ""
            playerName = ""
            isScoreSaved = false

            showCorrection = false
            awaitingNext = false
            correctionTitle = ""
            correctionText = ""

            loadNextQuestion()
        }
    }
}

class QuizViewModelFactory(
    private val application: Application,
    private val type: String,
    private val difficulty: Int
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuizViewModel(application, type, difficulty) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
