package com.example.projet_quiz.ui.quiz

import android.app.Application
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projet_quiz.data.quiz.*
import com.example.projet_quiz.data.settings.ModeManager
import com.example.projet_quiz.ui.notifications.PlayReadyNotification

@Composable
fun QuizScreen(type: String, difficulty: Int, onBack: () -> Unit) {
    val context = LocalContext.current
    val viewModel: QuizViewModel = viewModel(
        factory = QuizViewModelFactory(context.applicationContext as Application, type, difficulty)
    )
    val question = viewModel.currentQuestion
    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isPremium = ModeManager.isPremium(context)

    var canPlayNow by remember { mutableStateOf(ModeManager.canPlayNow(context)) }
    LaunchedEffect(viewModel.isFinished) {
        if (viewModel.isFinished && !isPremium) {
            ModeManager.setLastPlayNow(context)
            PlayReadyNotification.schedulePlayReadyNotification(context)
            canPlayNow = ModeManager.canPlayNow(context)
        }
    }

    val bg = Brush.verticalGradient(
        listOf(
            Color(0xFF1C7C4A),
            Color(0xFF239B5E),
            Color(0xFF2FBF71),
            Color(0xFF239B5E),
            Color(0xFF1C7C4A)
        )
    )
    val greenMain = Color(0xFF239B5E)
    val greenSoft = greenMain.copy(alpha = 0.35f)

    Box(
        modifier = Modifier.fillMaxSize().background(bg),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(0.95f).widthIn(max = 520.dp).padding(12.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2FBF6))
        ) {
            val scroll = rememberScrollState()
            Column(
                modifier = Modifier.fillMaxWidth()
                    .verticalScroll(scroll)
                    .padding(if (isLandscape) 16.dp else 20.dp),
                verticalArrangement = Arrangement.spacedBy(if (isLandscape) 10.dp else 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) Column@{
                Text(
                    "GeoMaster – Quiz",
                    fontSize = if (isLandscape) 20.sp else 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Thème : $type | Difficulté : $difficulty", color = Color.Gray)

                if (!viewModel.isFinished) {
                    GreenProgress(progress = (viewModel.questionIndex + 1f) / viewModel.totalQuestions.toFloat())
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Question ${viewModel.questionIndex + 1} / ${viewModel.totalQuestions}")
                        Text("Vies : ${viewModel.livesLeft} / ${viewModel.maxLives}")
                    }
                    TimerRow(secondsLeft = viewModel.secondsLeft)
                }

                Divider()

                if (viewModel.showCorrection && !viewModel.isFinished) {
                    val bgCard = Color(0xFFFFEBEE)
                    val titleColor = Color(0xFFB00020)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = bgCard)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(viewModel.correctionTitle, color = titleColor, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(6.dp))
                            Text(viewModel.correctionText, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(10.dp))
                            GreenButton(
                                text = "Question suivante",
                                enabled = viewModel.awaitingNext && !viewModel.isFinished
                            ) { viewModel.nextQuestionManually() }
                        }
                    }
                    return@Column
                }

                when {
                    (!isPremium && !canPlayNow && !viewModel.isFinished) -> {
                        val seconds = ModeManager.secondsUntilNextPlay(context)
                        Text(
                            "Mode gratuit : tu peux rejouer dans ${seconds}s",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(6.dp))
                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(999.dp)
                        ) { Text("Retour") }
                    }

                    question == null -> {
                        CircularProgressIndicator()
                        Text("Chargement…")
                    }

                    viewModel.isFinished -> {
                        val gameOver = viewModel.livesLeft == 0
                        Text(
                            if (gameOver) "Game Over !" else "Quiz terminé !",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text("Score : ${viewModel.totalScore} / ${viewModel.totalQuestions * 3}")

                        OutlinedTextField(
                            value = viewModel.playerName,
                            onValueChange = viewModel::onPlayerNameChange,
                            label = { Text("Votre nom / pseudo") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = greenMain,
                                unfocusedBorderColor = greenSoft,
                                focusedLabelColor = greenMain,
                                cursorColor = greenMain
                            )
                        )

                        GreenButton(
                            text = if (viewModel.isScoreSaved) "Score déjà enregistré" else "Enregistrer mon score",
                            enabled = !viewModel.isScoreSaved
                        ) { viewModel.saveScore() }

                        val replayEnabled = isPremium || canPlayNow
                        GreenButton(text = "Rejouer", enabled = replayEnabled) {
                            if (replayEnabled) viewModel.restart()
                        }

                        GreenButton("Retour à l'accueil") { onBack() }
                    }

                    else -> {
                        val enabled = !viewModel.awaitingNext && !viewModel.showCorrection
                        when (val q = question) {
                            is QuizQuestion.Qcm -> {
                                Text(q.data.text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                q.data.options.forEachIndexed { index, option ->
                                    GreenButton(option, enabled = enabled) { viewModel.answerQcm(index) }
                                }
                            }

                            is QuizQuestion.Precision -> {
                                Text(q.data.text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                OutlinedTextField(
                                    value = viewModel.userAnswerText,
                                    onValueChange = viewModel::onUserAnswerChange,
                                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    enabled = enabled,
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = greenMain,
                                        unfocusedBorderColor = greenSoft,
                                        focusedLabelColor = greenMain,
                                        cursorColor = greenMain
                                    )
                                )
                                GreenButton("Valider", enabled = enabled) { viewModel.validatePrecisionAnswer() }
                            }

                            is QuizQuestion.Insertion -> {
                                val data = q.data
                                Text(data.text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                data.baseItems.forEachIndexed { idx, label -> Text("${idx + 1}. $label") }
                                (0 until data.finalSize).forEach { pos ->
                                    GreenButton("Position ${pos + 1}", enabled = enabled) {
                                        viewModel.answerInsertion(pos)
                                    }
                                }
                            }

                            is QuizQuestion.Sort -> {
                                val data = q.data
                                val selection = viewModel.currentSortSelection
                                Text(data.text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                data.items.forEachIndexed { index, label ->
                                    val chosenPos = selection.indexOf(index)
                                    val txt = if (chosenPos >= 0) "${chosenPos + 1}. $label" else label
                                    GreenButton(txt, enabled = enabled) { viewModel.onSortItemSelected(index) }
                                }
                            }

                            is QuizQuestion.DynamicSort -> {
                                val data = q.data
                                val items = data.items
                                val placed = viewModel.dynamicSortSelection
                                val nextIndex = viewModel.dynamicSortNextIndex
                                Text(data.text, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                placed.forEachIndexed { pos, idx -> Text("${pos + 1}. ${items[idx]}") }
                                if (nextIndex < items.size) {
                                    Spacer(Modifier.height(6.dp))
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F3))
                                    ) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth()
                                                .padding(horizontal = 14.dp, vertical = 12.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = "À insérer :",
                                                color = Color(0xFF356B4F),
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = items[nextIndex],
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF1C7C4A)
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    (0..placed.size).forEach { pos ->
                                        GreenButton("Position ${pos + 1}", enabled = enabled) {
                                            viewModel.answerDynamicSort(pos)
                                        }
                                    }
                                }
                            }

                            null -> {}
                        }
                        Text("Score total : ${viewModel.totalScore}", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun TimerRow(secondsLeft: Int) {
    val urgent = secondsLeft in 1..5
    val color = if (urgent) Color(0xFFB00020) else Color(0xFF356B4F)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Text(text = "⏱ Temps : ${secondsLeft}s", color = color, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun GreenButton(text: String, enabled: Boolean = true, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val gradient = if (enabled) {
        Brush.linearGradient(listOf(Color(0xFF2FBF71), Color(0xFF239B5E)))
    } else {
        Brush.linearGradient(listOf(Color(0xFF9ADBB8), Color(0xFF7FCDA6)))
    }
    Box(
        modifier = Modifier.fillMaxWidth()
            .height(48.dp)
            .background(brush = gradient, shape = RoundedCornerShape(999.dp))
            .clickable(enabled = enabled, interactionSource = interaction, indication = null) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun GreenProgress(progress: Float) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .height(8.dp)
            .background(Color(0xFFDFF3EA), RoundedCornerShape(999.dp))
    ) {
        Box(
            modifier = Modifier.fillMaxHeight()
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .background(
                    brush = Brush.linearGradient(listOf(Color(0xFF2FBF71), Color(0xFF239B5E))),
                    shape = RoundedCornerShape(999.dp)
                )
        )
    }
}
