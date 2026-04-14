package com.cristian.matekidsapps.ui.screens.game

import android.media.AudioManager
import android.media.MediaPlayer
import android.media.ToneGenerator
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.cristian.matekidsapps.R
import com.cristian.matekidsapps.viewmodel.GameViewModel

@Composable
fun GameScreen(
    navController: NavController,
    level: Int,
    gameViewModel: GameViewModel = viewModel()
) {
    val uiState by gameViewModel.uiState.collectAsState()
    val context = LocalContext.current
    val feedbackScale = remember { Animatable(0.8f) }
    val scrollState = rememberScrollState()

    LaunchedEffect(level) {
        gameViewModel.startLevel(level)
    }

    LaunchedEffect(uiState.gameFinished) {
        if (uiState.gameFinished) {
            val passed = if (uiState.passedLevel) 1 else 0
            val isLast = if (uiState.isLastLevel) 1 else 0

            navController.navigate(
                "result/${uiState.score}/${uiState.maxQuestions}/${uiState.level}/$passed/$isLast"
            ) {
                popUpTo("game/1") { inclusive = false }
            }
        }
    }

    LaunchedEffect(uiState.isAnswerCorrect) {
        if (uiState.isAnswerCorrect != null) {
            feedbackScale.snapTo(0.8f)
            feedbackScale.animateTo(
                targetValue = 1.15f,
                animationSpec = tween(220)
            )
            feedbackScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(180)
            )

            if (uiState.isAnswerCorrect == true) {
                val mediaPlayer = MediaPlayer.create(context, R.raw.correcto)
                mediaPlayer?.setOnCompletionListener { player ->
                    player.release()
                }
                mediaPlayer?.start()
            } else {
                ToneGenerator(AudioManager.STREAM_MUSIC, 80).startTone(
                    ToneGenerator.TONE_PROP_NACK,
                    250
                )
            }
        }
    }

    val fondoPantalla = Color(0xFFFFF3E0)
    val cardColor = Color(0xFFFFFDE7)
    val colorTitulo = Color(0xFF4A148C)
    val colorPregunta = Color(0xFF1565C0)
    val colorTextoOscuro = Color(0xFF212121)
    val colorBorde = Color(0xFFFF9800)
    val colorBoton = Color(0xFFFF7043)

    val colorMensaje = when (uiState.isAnswerCorrect) {
        true -> Color(0xFF2E7D32)
        false -> Color(0xFFC62828)
        null -> Color(0xFF37474F)
    }

    val emojiFeedback = when (uiState.isAnswerCorrect) {
        true -> "🎉"
        false -> "😅"
        null -> "✏️"
    }

    val optionEmojis = listOf("🌟", "🚀", "🎈", "🧩")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoPantalla)
            .verticalScroll(scrollState)
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎯 ¡Hora de jugar! 🎈",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorTitulo
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Nivel ${uiState.level} • Pregunta ${uiState.questionCount} de ${uiState.maxQuestions}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorTextoOscuro
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = cardColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = uiState.exerciseTitle,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorTitulo
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = uiState.questionText,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorPregunta
                )

                Spacer(modifier = Modifier.height(18.dp))

                if (uiState.isMultipleChoice) {
                    Text(
                        text = "👉 Elige el resultado correcto",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorTextoOscuro
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    val optionA = uiState.options.getOrNull(0) ?: 0
                    val optionB = uiState.options.getOrNull(1) ?: 0
                    val optionC = uiState.options.getOrNull(2) ?: 0
                    val optionD = uiState.options.getOrNull(3) ?: 0

                    Row(modifier = Modifier.fillMaxWidth()) {
                        OptionCard(
                            value = optionA,
                            emoji = optionEmojis[0],
                            isSelected = uiState.userAnswer == optionA.toString(),
                            isCorrectOption = uiState.isAnswerCorrect != null && optionA == uiState.correctAnswer,
                            isWrongSelected = uiState.isAnswerCorrect == false && uiState.userAnswer == optionA.toString(),
                            enabled = uiState.isAnswerCorrect == null,
                            defaultColor = Color(0xFFFFF3E0),
                            onClick = { gameViewModel.onOptionSelected(optionA) },
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        OptionCard(
                            value = optionB,
                            emoji = optionEmojis[1],
                            isSelected = uiState.userAnswer == optionB.toString(),
                            isCorrectOption = uiState.isAnswerCorrect != null && optionB == uiState.correctAnswer,
                            isWrongSelected = uiState.isAnswerCorrect == false && uiState.userAnswer == optionB.toString(),
                            enabled = uiState.isAnswerCorrect == null,
                            defaultColor = Color(0xFFE8F5E9),
                            onClick = { gameViewModel.onOptionSelected(optionB) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        OptionCard(
                            value = optionC,
                            emoji = optionEmojis[2],
                            isSelected = uiState.userAnswer == optionC.toString(),
                            isCorrectOption = uiState.isAnswerCorrect != null && optionC == uiState.correctAnswer,
                            isWrongSelected = uiState.isAnswerCorrect == false && uiState.userAnswer == optionC.toString(),
                            enabled = uiState.isAnswerCorrect == null,
                            defaultColor = Color(0xFFF3E5F5),
                            onClick = { gameViewModel.onOptionSelected(optionC) },
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        OptionCard(
                            value = optionD,
                            emoji = optionEmojis[3],
                            isSelected = uiState.userAnswer == optionD.toString(),
                            isCorrectOption = uiState.isAnswerCorrect != null && optionD == uiState.correctAnswer,
                            isWrongSelected = uiState.isAnswerCorrect == false && uiState.userAnswer == optionD.toString(),
                            enabled = uiState.isAnswerCorrect == null,
                            defaultColor = Color(0xFFE3F2FD),
                            onClick = { gameViewModel.onOptionSelected(optionD) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    OutlinedTextField(
                        value = uiState.userAnswer,
                        onValueChange = { gameViewModel.onAnswerChanged(it) },
                        enabled = uiState.isAnswerCorrect == null,
                        label = {
                            Text(
                                text = "Escribe tu respuesta ✏️",
                                color = colorTextoOscuro
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = colorTextoOscuro,
                            unfocusedTextColor = colorTextoOscuro,
                            disabledTextColor = colorTextoOscuro,
                            cursorColor = colorTitulo,
                            focusedBorderColor = colorBorde,
                            unfocusedBorderColor = colorBorde,
                            disabledBorderColor = colorBorde,
                            focusedLabelColor = colorTextoOscuro,
                            unfocusedLabelColor = colorTextoOscuro,
                            disabledLabelColor = colorTextoOscuro,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            disabledContainerColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        if (uiState.message.isNotEmpty()) {
            Text(
                text = "$emojiFeedback ${uiState.message}",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = colorMensaje,
                modifier = Modifier.graphicsLayer(
                    scaleX = feedbackScale.value,
                    scaleY = feedbackScale.value
                )
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        if (uiState.isAnswerCorrect == false) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, Color(0xFFFFB300)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "📘 Aprende con esta respuesta",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5D4037)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "La respuesta correcta es: ${uiState.correctAnswer} ✅",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1565C0)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        Text(
            text = "⭐ Puntaje: ${uiState.score}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = colorTextoOscuro
        )

        Spacer(modifier = Modifier.height(18.dp))

        if (uiState.isAnswerCorrect == null) {
            Button(
                onClick = { gameViewModel.checkAnswer() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorBoton,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Revisar respuesta 🚀",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            Button(
                onClick = { gameViewModel.nextQuestion() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF43A047),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Siguiente pregunta 👉",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun OptionCard(
    value: Int,
    emoji: String,
    isSelected: Boolean,
    isCorrectOption: Boolean,
    isWrongSelected: Boolean,
    enabled: Boolean,
    defaultColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = when {
        isCorrectOption -> Color(0xFF43A047)
        isWrongSelected -> Color(0xFFE53935)
        isSelected -> Color(0xFF42A5F5)
        else -> defaultColor
    }

    val contentColor = if (
        isCorrectOption || isWrongSelected || isSelected
    ) {
        Color.White
    } else {
        Color(0xFF212121)
    }

    val topEmoji = when {
        isCorrectOption -> "✅"
        isWrongSelected -> "❌"
        else -> emoji
    }

    val helperText = when {
        isCorrectOption -> "Correcta"
        isWrongSelected -> "Tu elección"
        isSelected && enabled -> "Elegida"
        else -> ""
    }

    Card(
        modifier = modifier
            .height(118.dp)
            .clickable(enabled = enabled) { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = topEmoji,
                fontSize = 26.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value.toString(),
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = contentColor
            )

            if (helperText.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = helperText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            }
        }
    }
}



