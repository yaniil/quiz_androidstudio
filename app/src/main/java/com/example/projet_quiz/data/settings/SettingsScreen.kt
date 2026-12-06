package com.example.projet_quiz.ui.settings

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projet_quiz.data.settings.ModeManager

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var isPremium by remember { mutableStateOf(ModeManager.isPremium(context)) }

    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isWide = config.screenWidthDp >= 600
    val compact = isLandscape || config.screenWidthDp < 360

    val hPad = if (isWide) 32.dp else 16.dp
    val vPad = if (isLandscape) 10.dp else 18.dp
    val gap = if (compact) 10.dp else 14.dp

    val cardMaxWidth = when {
        isWide -> 820.dp
        isLandscape -> 700.dp
        else -> 520.dp
    }

    val headerTitleSize = if (compact) 20.sp else 22.sp
    val headerSubSize = if (compact) 12.sp else 13.sp

    val itemTitleSize = if (compact) 15.sp else 16.sp
    val itemSubSize = if (compact) 12.sp else 13.sp

    val iconBox = if (compact) 40.dp else 44.dp
    val iconCorner = if (compact) 12.dp else 14.dp

    val headerPad = if (compact) 16.dp else 18.dp
    val itemPadV = if (compact) 14.dp else 16.dp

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
                    shape = RoundedCornerShape(32.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF2FBF6)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(headerPad)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(iconBox)
                                    .background(
                                        brush = Brush.linearGradient(
                                            listOf(Color(0xFF2FBF71), Color(0xFF239B5E))
                                        ),
                                        shape = RoundedCornerShape(iconCorner)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Settings, null, tint = Color.White)
                            }
                            Spacer(Modifier.width(if (compact) 10.dp else 12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    "Paramètres",
                                    fontSize = headerTitleSize,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    "Mode de jeu et préférences",
                                    fontSize = headerSubSize,
                                    color = Color(0xFF356B4F),
                                    maxLines = if (compact) 1 else 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = if (compact) 8.dp else 10.dp),
                            color = Color(0x22000000)
                        )

                        Text("Mode de jeu", fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Choisis entre le mode gratuit limité ou le mode payant illimité.",
                            fontSize = headerSubSize,
                            color = Color(0xFF356B4F)
                        )
                    }
                }

                ModeCard(
                    selected = !isPremium,
                    title = "Gratuit",
                    subtitle = "Temps d’attente entre les parties.",
                    icon = Icons.Default.Star,
                    compact = compact,
                    iconBox = iconBox,
                    iconCorner = iconCorner,
                    titleSize = itemTitleSize,
                    subtitleSize = itemSubSize,
                    padV = itemPadV
                ) {
                    try { ModeManager.setPremium(context, false) } catch (_: Throwable) {}
                    isPremium = false
                }

                ModeCard(
                    selected = isPremium,
                    title = "Payant",
                    subtitle = "Aucune limitation, jeu illimité.",
                    icon = Icons.Default.Lock,
                    compact = compact,
                    iconBox = iconBox,
                    iconCorner = iconCorner,
                    titleSize = itemTitleSize,
                    subtitleSize = itemSubSize,
                    padV = itemPadV
                ) {
                    try { ModeManager.setPremium(context, true) } catch (_: Throwable) {}
                    isPremium = true
                }

                NoRippleButton(
                    text = "Retour",
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (compact) 46.dp else 50.dp)
                )

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun ModeCard(
    selected: Boolean,
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    compact: Boolean,
    iconBox: Dp,
    iconCorner: Dp,
    titleSize: androidx.compose.ui.unit.TextUnit,
    subtitleSize: androidx.compose.ui.unit.TextUnit,
    padV: Dp,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(if (compact) 22.dp else 24.dp)

    val bg = if (selected) Color(0xFFDCF7E8) else Color(0xFFF2FBF6)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(bg, shape)
            .clickable(interactionSource = interactionSource, indication = null) { onClick() }
            .padding(horizontal = 18.dp, vertical = padV)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(iconBox)
                    .background(
                        brush = Brush.linearGradient(
                            listOf(Color(0xFF2FBF71), Color(0xFF239B5E))
                        ),
                        shape = RoundedCornerShape(iconCorner)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.White)
            }

            Spacer(Modifier.width(if (compact) 12.dp else 14.dp))

            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        title,
                        fontSize = titleSize,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (selected) {
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            Icons.Default.Check,
                            null,
                            tint = Color(0xFF239B5E),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Text(
                    subtitle,
                    fontSize = subtitleSize,
                    color = Color(0xFF356B4F),
                    maxLines = if (compact) 1 else 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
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
