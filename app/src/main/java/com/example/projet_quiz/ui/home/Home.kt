package com.example.projet_quiz.ui.home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(
    onPlayClick: () -> Unit,
    onScoresClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val viewModel: HomeViewModel = viewModel()
    val isPremium = viewModel.isPremium
    val canPlay = viewModel.canPlay
    val remainingSeconds = viewModel.remainingSeconds

    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isWide = config.screenWidthDp >= 600

    val hPad = if (isWide) 32.dp else 16.dp
    val vPad = if (isLandscape) 8.dp else 18.dp
    val gap = if (isLandscape) 10.dp else 14.dp

    val cardMaxWidth = when {
        isWide -> 820.dp
        isLandscape -> 640.dp
        else -> 440.dp
    }

    val heroPadding = if (isLandscape) 14.dp else 22.dp
    val logoSize = if (isLandscape) 44.dp else 64.dp
    val titleSize = if (isLandscape) 22.sp else 30.sp
    val subtitleSize = if (isLandscape) 11.sp else 13.sp
    val logoTextSize = if (isLandscape) 14.sp else 18.sp

    val bg = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1C7C4A),
            Color(0xFF239B5E),
            Color(0xFF2FBF71),
            Color(0xFF239B5E),
            Color(0xFF1C7C4A)
        )
    )

    val scroll = rememberScrollState()

    Box(
        modifier = Modifier.fillMaxSize().background(bg),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(horizontal = hPad, vertical = vPad),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = cardMaxWidth),
                verticalArrangement = Arrangement.spacedBy(gap),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    shape = RoundedCornerShape(if (isLandscape) 26.dp else 32.dp),
                    elevation = CardDefaults.cardElevation(if (isLandscape) 8.dp else 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(heroPadding),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(logoSize)
                                .background(
                                    brush = Brush.linearGradient(
                                        listOf(Color(0xFF2FBF71), Color(0xFF239B5E))
                                    ),
                                    shape = RoundedCornerShape(if (isLandscape) 16.dp else 18.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "GQ",
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = logoTextSize
                            )
                        }

                        Spacer(Modifier.height(if (isLandscape) 8.dp else 12.dp))

                        Text(
                            "GeoMaster",
                            fontSize = titleSize,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            if (isPremium) "Version Premium" else "Version Gratuite",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            fontSize = subtitleSize
                        )
                    }
                }

                ActionCard(
                    icon = Icons.Default.PlayArrow,
                    title = "Jouer",
                    subtitle = if (!isPremium && !canPlay) "Disponible dans ${remainingSeconds}s" else "Lancer un quiz",
                    enabled = isPremium || canPlay,
                    compact = isLandscape,
                    onClick = {
                        viewModel.onPlayStarted()
                        onPlayClick()
                    }
                )

                ActionCard(
                    icon = Icons.Default.Star,
                    title = "Tableau d'honneur",
                    subtitle = "Voir les meilleurs scores",
                    compact = isLandscape,
                    onClick = onScoresClick
                )

                ActionCard(
                    icon = Icons.Default.Settings,
                    title = "Paramètres",
                    subtitle = "Thème, mode, préférences",
                    compact = isLandscape,
                    onClick = onSettingsClick
                )

                Spacer(Modifier.height(if (isLandscape) 6.dp else 10.dp))
            }
        }
    }
}

@Composable
private fun ActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    enabled: Boolean = true,
    compact: Boolean = false,
    onClick: () -> Unit
) {
    val containerColor =
        if (enabled) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.90f)
        else MaterialTheme.colorScheme.surface.copy(alpha = 0.55f)

    val vPad = if (compact) 12.dp else 16.dp
    val hPad = if (compact) 16.dp else 18.dp
    val iconBox = if (compact) 40.dp else 44.dp
    val iconSize = if (compact) 18.dp else 20.dp
    val titleSize = if (compact) 16.sp else 18.sp
    val subtitleSize = if (compact) 12.sp else 13.sp

    Card(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(if (compact) 20.dp else 24.dp),
        elevation = CardDefaults.cardElevation(if (enabled) (if (compact) 5.dp else 6.dp) else 0.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = hPad, vertical = vPad),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(iconBox)
                    .background(
                        brush = Brush.linearGradient(
                            listOf(Color(0xFF2FBF71), Color(0xFF239B5E))
                        ),
                        shape = RoundedCornerShape(if (compact) 12.dp else 14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(iconSize))
            }

            Spacer(Modifier.width(if (compact) 12.dp else 14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = titleSize, fontWeight = FontWeight.SemiBold)
                Text(
                    subtitle,
                    fontSize = subtitleSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f),
                    maxLines = if (compact) 1 else 2
                )
            }
        }
    }
}
