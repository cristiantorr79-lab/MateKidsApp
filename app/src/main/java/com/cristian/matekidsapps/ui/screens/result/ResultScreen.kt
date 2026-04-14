package com.cristian.matekidsapps.ui.screens.result

import android.media.MediaPlayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.cristian.matekidsapps.R
import com.cristian.matekidsapps.data.ProgressRepository

@Composable
fun ResultScreen(
    navController: NavController,
    score: Int,
    total: Int,
    level: Int,
    passedLevel: Boolean,
    isLastLevel: Boolean
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val progressRepository = remember { ProgressRepository(context.applicationContext) }

    val requiredToPass = when {
        total <= 5 -> 3
        total <= 7 -> 4
        total <= 9 -> 5
        else -> 6
    }

    val remainingToPass = (requiredToPass - score).coerceAtLeast(0)

    val message = when {
        passedLevel && isLastLevel -> "👑 ¡Terminaste todos los niveles!"
        passedLevel -> "🎉 ¡Nivel superado!"
        else -> "💪 Sigue practicando"
    }

    val detailMessage = when {
        passedLevel && isLastLevel ->
            "Lograste $score respuestas correctas de $total. ¡Completaste todo MateKids!"
        passedLevel ->
            "Lograste $score respuestas correctas de $total. ¡Ya puedes pasar al nivel ${level + 1}!"
        remainingToPass == 1 ->
            "Tuviste $score respuestas correctas de $total. Te faltó solo 1 para pasar."
        else ->
            "Tuviste $score respuestas correctas de $total. Te faltaron $remainingToPass para pasar."
    }

    val helpMessage = when {
        passedLevel && isLastLevel -> "Eres una máquina de las matemáticas. 🧠✨"
        passedLevel -> "Sigue así. Vas avanzando muy bien. 🚀"
        else -> "No pasa nada. Practicar también es aprender. 😊"
    }

    val emoji = when {
        passedLevel && isLastLevel -> "🏆"
        passedLevel -> "🚀"
        else -> "🙂"
    }

    val fondo = when {
        passedLevel && isLastLevel -> Color(0xFFFFF8E1)
        passedLevel -> Color(0xFFE8F5E9)
        else -> Color(0xFFE3F2FD)
    }

    val colorPrincipal = when {
        passedLevel && isLastLevel -> Color(0xFFF57F17)
        passedLevel -> Color(0xFF2E7D32)
        else -> Color(0xFF1565C0)
    }

    val colorBotonPrincipal = when {
        passedLevel -> Color(0xFF43A047)
        else -> Color(0xFFFF7043)
    }

    val emojiScale = remember { Animatable(0.4f) }
    val scoreScale = remember { Animatable(0.7f) }

    val infiniteTransition = rememberInfiniteTransition(label = "emojiFloating")
    val emojiOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -10f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "emojiOffset"
    )

    LaunchedEffect(level, score, total, passedLevel, isLastLevel) {
        progressRepository.saveLevelProgress(
            level = level,
            passedLevel = passedLevel,
            isLastLevel = isLastLevel,
            score = score,
            total = total
        )

        emojiScale.snapTo(0.4f)
        emojiScale.animateTo(
            targetValue = 1.25f,
            animationSpec = tween(350)
        )
        emojiScale.animateTo(
            targetValue = 1f,
            animationSpec = tween(250)
        )

        scoreScale.snapTo(0.7f)
        scoreScale.animateTo(
            targetValue = 1.08f,
            animationSpec = tween(350)
        )
        scoreScale.animateTo(
            targetValue = 1f,
            animationSpec = tween(250)
        )

        if (passedLevel) {
            val mediaPlayer = MediaPlayer.create(context, R.raw.correcto)
            mediaPlayer?.setOnCompletionListener { player ->
                player.release()
            }
            mediaPlayer?.start()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .verticalScroll(scrollState)
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎯 Resultado del nivel $level",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorPrincipal
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = emoji,
                    fontSize = 64.sp,
                    modifier = Modifier.graphicsLayer(
                        scaleX = emojiScale.value,
                        scaleY = emojiScale.value,
                        translationY = emojiOffset
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = message,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorPrincipal
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = detailMessage,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF424242)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = helpMessage,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF6A1B9A)
                )

                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ResultInfoCard(
                        title = "⭐ Tu puntaje",
                        value = "$score / $total",
                        valueColor = Color(0xFF6A1B9A),
                        modifier = Modifier.weight(1f),
                        scale = scoreScale.value
                    )

                    ResultInfoCard(
                        title = "🎯 Meta",
                        value = "$requiredToPass / $total",
                        valueColor = colorPrincipal,
                        modifier = Modifier.weight(1f),
                        scale = 1f
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                if (passedLevel && !isLastLevel) {
                    navController.navigate("game/${level + 1}") {
                        popUpTo("home")
                    }
                } else if (passedLevel && isLastLevel) {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                } else {
                    navController.navigate("game/$level") {
                        popUpTo("home")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorBotonPrincipal,
                contentColor = Color.White
            )
        ) {
            Text(
                text = when {
                    passedLevel && !isLastLevel -> "➡️ Siguiente nivel"
                    passedLevel && isLastLevel -> "🏁 Terminar juego"
                    else -> "🔄 Reintentar nivel"
                },
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1E88E5),
                contentColor = Color.White
            )
        ) {
            Text(
                text = "🏠 Volver al inicio",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ResultInfoCard(
    title: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier,
    scale: Float = 1f
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp, horizontal = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF455A64)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = valueColor,
                modifier = Modifier.graphicsLayer(
                    scaleX = scale,
                    scaleY = scale
                )
            )
        }
    }
}
