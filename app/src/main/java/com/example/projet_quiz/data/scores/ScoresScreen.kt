package com.example.projet_quiz.data.scores

import android.app.Application
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScoresScreen(
    onBack: () -> Unit,
    initialTheme: String = "capitale",
    initialDifficulty: Int = 1
) {
    val context = LocalContext.current
    val viewModel: ScoresViewModel = viewModel(
        factory = ScoresViewModelFactory(
            application = context.applicationContext as Application,
            initialTheme = initialTheme,
            initialDifficulty = initialDifficulty
        )
    )

    val quizTypes = listOf("capitale", "population", "superficie")
    val difficulties = listOf(1, 2, 3)

    val theme = viewModel.theme
    val difficulty = viewModel.difficulty
    val scores = viewModel.scores
    val isLoading = viewModel.isLoading

    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isWide = config.screenWidthDp >= 600
    val compact = isLandscape && !isWide

    val hPad = if (isWide) 32.dp else 16.dp
    val vPad = if (compact) 10.dp else 18.dp
    val gap = if (compact) 10.dp else 14.dp

    val buttonHeight = if (compact) 46.dp else 50.dp
    val chipHeight = if (compact) 34.dp else 40.dp
    val cardMaxWidth = when {
        isWide -> 900.dp
        isLandscape -> 900.dp
        else -> 520.dp
    }

    val headerTitleSize = if (compact) 18.sp else 24.sp
    val headerSubSize = if (compact) 11.sp else 13.sp
    val headerPad = if (compact) 12.dp else 18.dp

    val tableMaxHeight = when {
        isWide -> 480.dp
        isLandscape -> 220.dp
        else -> 330.dp
    }

    val bg = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1C7C4A),
            Color(0xFF239B5E),
            Color(0xFF2FBF71),
            Color(0xFF239B5E),
            Color(0xFF1C7C4A)
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = hPad, vertical = 12.dp)
            ) {
                NoRippleButton(
                    text = "Retour",
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth().height(buttonHeight)
                )
            }
        }
    ) { innerPadding ->
        val screenScroll = rememberScrollState()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(innerPadding)
                .padding(horizontal = hPad, vertical = vPad),
            contentAlignment = Alignment.TopCenter
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = cardMaxWidth),
                shape = RoundedCornerShape(if (compact) 24.dp else 30.dp),
                elevation = CardDefaults.cardElevation(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF2FBF6))
            ) {
                if (compact) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 240.dp)
                            .padding(headerPad),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(0.95f)
                                .fillMaxHeight()
                                .verticalScroll(screenScroll),
                            verticalArrangement = Arrangement.spacedBy(gap)
                        ) {
                            HeaderBlock(
                                compact = true,
                                titleSize = headerTitleSize,
                                subSize = headerSubSize
                            )

                            Text(
                                text = "Thème",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                            )

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                maxItemsInEachRow = 3
                            ) {
                                quizTypes.forEach { t ->
                                    SegChip(
                                        text = t,
                                        selected = (theme == t),
                                        height = chipHeight,
                                        modifier = Modifier.widthIn(min = 92.dp),
                                        onClick = { viewModel.onThemeChange(t) }
                                    )
                                }
                            }

                            Text(
                                text = "Difficulté",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                difficulties.forEach { d ->
                                    SegChip(
                                        text = d.toString(),
                                        selected = (difficulty == d),
                                        height = chipHeight,
                                        modifier = Modifier.weight(1f),
                                        onClick = { viewModel.onDifficultyChange(d) }
                                    )
                                }
                            }

                            when {
                                isLoading -> {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                        Spacer(Modifier.width(10.dp))
                                        Text("Chargement…", color = Color(0xFF356B4F), fontSize = 12.sp)
                                    }
                                }

                                scores.isEmpty() -> {
                                    Text(
                                        text = "Aucun score pour cette combinaison.",
                                        color = Color(0xFF356B4F),
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .weight(1.25f)
                                .fillMaxHeight()
                        ) {
                            if (!isLoading && scores.isNotEmpty()) {
                                ScoresTable(
                                    scores = scores,
                                    maxHeight = tableMaxHeight,
                                    fillHeight = true
                                )
                            } else {
                                Spacer(Modifier.fillMaxSize())
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(screenScroll)
                            .padding(headerPad),
                        verticalArrangement = Arrangement.spacedBy(gap)
                    ) {
                        HeaderBlock(
                            compact = false,
                            titleSize = headerTitleSize,
                            subSize = headerSubSize
                        )

                        Text(
                            text = "Thème",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            maxItemsInEachRow = when {
                                isWide -> 3
                                isLandscape -> 3
                                else -> 2
                            }
                        ) {
                            quizTypes.forEach { t ->
                                SegChip(
                                    text = t,
                                    selected = (theme == t),
                                    height = chipHeight,
                                    modifier = Modifier.widthIn(min = 110.dp),
                                    onClick = { viewModel.onThemeChange(t) }
                                )
                            }
                        }

                        Text(
                            text = "Difficulté",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            difficulties.forEach { d ->
                                SegChip(
                                    text = d.toString(),
                                    selected = (difficulty == d),
                                    height = chipHeight,
                                    modifier = Modifier.weight(1f),
                                    onClick = { viewModel.onDifficultyChange(d) }
                                )
                            }
                        }

                        HorizontalDivider(color = Color(0x22000000))

                        when {
                            isLoading -> {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                    Spacer(Modifier.width(10.dp))
                                    Text("Chargement…", color = Color(0xFF356B4F))
                                }
                            }

                            scores.isEmpty() -> {
                                Text(
                                    text = "Aucun score pour cette combinaison.",
                                    color = Color(0xFF356B4F)
                                )
                            }

                            else -> {
                                ScoresTable(scores = scores, maxHeight = tableMaxHeight, fillHeight = false)
                            }
                        }

                        Spacer(Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderBlock(compact: Boolean, titleSize: TextUnit, subSize: TextUnit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(if (compact) 38.dp else 44.dp)
                .background(
                    brush = Brush.linearGradient(listOf(Color(0xFF2FBF71), Color(0xFF239B5E))),
                    shape = RoundedCornerShape(if (compact) 12.dp else 14.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Star, contentDescription = null, tint = Color.White)
        }

        Column(Modifier.weight(1f)) {
            Text(
                text = "Tableau d'honneur",
                fontSize = titleSize,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "Classement par thème et difficulté (Top 20).",
                fontSize = subSize,
                color = Color(0xFF356B4F),
                maxLines = if (compact) 1 else 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }

    HorizontalDivider(color = Color(0x22000000))
}

@Composable
private fun SegChip(
    text: String,
    selected: Boolean,
    height: Dp,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interaction = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(14.dp)
    val bg = if (selected) Color(0xFFDCF7E8) else Color(0xFFF1F5F3)
    val content = if (selected) Color(0xFF1C7C4A) else Color(0xFF356B4F)

    Box(
        modifier = modifier
            .height(height)
            .background(bg, shape)
            .clickable(interactionSource = interaction, indication = null) { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = content,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            fontSize = 13.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ScoresTable(
    scores: List<ScoreEntity>,
    maxHeight: Dp,
    fillHeight: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().then(if (fillHeight) Modifier.fillMaxHeight() else Modifier),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F3)),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF239B5E).copy(alpha = 0.10f))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Rang", modifier = Modifier.width(54.dp), fontWeight = FontWeight.SemiBold, color = Color(0xFF356B4F))
                Text("Joueur", modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold, color = Color(0xFF356B4F))
                Text("Score", fontWeight = FontWeight.SemiBold, color = Color(0xFF356B4F))
            }

            HorizontalDivider(color = Color(0x22000000))

            val listMod = if (fillHeight) {
                Modifier.fillMaxSize()
            } else {
                Modifier.fillMaxWidth().heightIn(max = maxHeight)
            }

            LazyColumn(modifier = listMod) {
                itemsIndexed(scores) { index, s ->
                    ScoreRow(rank = index + 1, score = s)
                    if (index != scores.lastIndex) HorizontalDivider(color = Color(0x11000000))
                }
            }
        }
    }
}

@Composable
private fun ScoreRow(rank: Int, score: ScoreEntity) {
    val stripe = if (rank % 2 == 0) 0.04f else 0f
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF239B5E).copy(alpha = stripe))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "$rank.", modifier = Modifier.width(54.dp), fontWeight = FontWeight.SemiBold)
        Text(
            text = score.playerName,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(text = "${score.score}", fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun NoRippleButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(999.dp)

    Box(
        modifier = modifier
            .background(Color(0xFFF2FBF6), shape)
            .clickable(interactionSource = interactionSource, indication = null) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.linearGradient(listOf(Color(0xFF2FBF71), Color(0xFF239B5E))),
                    shape = shape
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(1.dp)
                .background(Color(0xFFF2FBF6), shape),
            contentAlignment = Alignment.Center
        ) {
            Text(text, fontWeight = FontWeight.SemiBold, color = Color(0xFF1C7C4A))
        }
    }
}
