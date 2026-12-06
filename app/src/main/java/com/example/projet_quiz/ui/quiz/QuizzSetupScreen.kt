package com.example.projet_quiz.ui.quiz

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.MenuAnchorType
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizSetupScreen(
    onStartQuiz: (String, Int) -> Unit,
    onBack: () -> Unit
) {
    var selectedType by remember { mutableStateOf("capitale") }
    var selectedDifficulty by remember { mutableIntStateOf(1) }

    val quizTypes = listOf("capitale", "population", "superficie")
    val difficulties = listOf(1, 2, 3)

    val config = LocalConfiguration.current
    val isLandscape = config.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isWide = config.screenWidthDp >= 600
    val compact = isLandscape && !isWide

    val hPad = if (isWide) 32.dp else 16.dp
    val vPad = if (compact) 10.dp else 18.dp
    val gap = if (compact) 10.dp else 14.dp

    val cardMaxWidth = when {
        isWide -> 820.dp
        isLandscape -> 700.dp
        else -> 520.dp
    }

    val titleSize = if (compact) 20.sp else 22.sp
    val subSize = if (compact) 12.sp else 13.sp
    val cardPad = if (compact) 14.dp else 18.dp

    val fieldHeight = if (compact) 48.dp else 56.dp
    val primaryBtnH = if (compact) 44.dp else 52.dp
    val secondaryBtnH = if (compact) 44.dp else 50.dp

    val bg = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1C7C4A),
            Color(0xFF239B5E),
            Color(0xFF2FBF71),
            Color(0xFF239B5E),
            Color(0xFF1C7C4A)
        )
    )

    val cardScroll = rememberScrollState()

    Box(
        modifier = Modifier.fillMaxSize().background(bg),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = hPad, vertical = vPad),
            verticalArrangement = Arrangement.spacedBy(gap),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = cardMaxWidth)
                    .weight(1f, fill = false),
                shape = RoundedCornerShape(if (compact) 26.dp else 32.dp),
                elevation = CardDefaults.cardElevation(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF2FBF6))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(cardScroll)
                        .padding(cardPad),
                    verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 10.dp)
                ) {
                    Text(
                        text = "Paramètres du quiz",
                        fontSize = titleSize,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Choisis le type et la difficulté",
                        fontSize = subSize,
                        color = Color(0xFF356B4F),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    HorizontalDivider(color = Color(0x22000000))

                    GreenDropdown(
                        label = "Type",
                        options = quizTypes,
                        selected = selectedType,
                        onSelect = { selectedType = it },
                        compact = compact,
                        fieldHeight = fieldHeight
                    )

                    GreenDropdown(
                        label = "Difficulté",
                        options = difficulties.map { it.toString() },
                        selected = selectedDifficulty.toString(),
                        onSelect = { selectedDifficulty = it.toInt() },
                        compact = compact,
                        fieldHeight = fieldHeight
                    )
                }
            }

            if (compact) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = cardMaxWidth),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    NoRippleFilledButton(
                        text = "Commencer",
                        onClick = { onStartQuiz(selectedType, selectedDifficulty) },
                        modifier = Modifier.weight(1f).height(primaryBtnH)
                    )
                    NoRippleOutlinedButton(
                        text = "Retour",
                        onClick = onBack,
                        modifier = Modifier.weight(1f).height(primaryBtnH)
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = cardMaxWidth),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    NoRippleFilledButton(
                        text = "Commencer",
                        onClick = { onStartQuiz(selectedType, selectedDifficulty) },
                        modifier = Modifier.fillMaxWidth().height(primaryBtnH)
                    )
                    NoRippleOutlinedButton(
                        text = "Retour",
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth().height(secondaryBtnH)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GreenDropdown(
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    compact: Boolean,
    fieldHeight: Dp
) {
    var expanded by remember { mutableStateOf(false) }
    val labelSize = if (compact) 13.sp else 14.sp
    val textSize = if (compact) 14.sp else 15.sp

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            label,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1C7C4A),
            fontSize = labelSize
        )
        Spacer(Modifier.height(if (compact) 4.dp else 6.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selected,
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                textStyle = TextStyle(fontSize = textSize),
                modifier = Modifier
                    .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
                    .fillMaxWidth()
                    .height(fieldHeight),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF239B5E),
                    unfocusedBorderColor = Color(0xFFB7DCC7),
                    focusedContainerColor = Color(0xFFF1F5F3),
                    unfocusedContainerColor = Color(0xFFF1F5F3),
                    focusedTextColor = Color(0xFF1C7C4A),
                    unfocusedTextColor = Color(0xFF356B4F),
                    cursorColor = Color(0xFF239B5E)
                ),
                shape = RoundedCornerShape(16.dp)
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                options.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item) },
                        onClick = {
                            onSelect(item)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun NoRippleFilledButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interaction = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(999.dp)

    Box(
        modifier = modifier
            .background(
                brush = Brush.linearGradient(listOf(Color(0xFF2FBF71), Color(0xFF239B5E))),
                shape = shape
            )
            .clickable(interactionSource = interaction, indication = null) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun NoRippleOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interaction = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(999.dp)

    Box(
        modifier = modifier
            .background(Color(0xFFF2FBF6), shape)
            .clickable(interactionSource = interaction, indication = null) { onClick() },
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
