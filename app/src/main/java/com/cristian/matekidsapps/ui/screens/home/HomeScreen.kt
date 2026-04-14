
package com.cristian.matekidsapps.ui.screens.home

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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.cristian.matekidsapps.data.ProgressRepository
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val progressRepository = remember { ProgressRepository(context.applicationContext) }
    val firebaseAuth = remember { FirebaseAuth.getInstance() }

    var lastUnlockedLevel by remember { mutableIntStateOf(1) }
    var gamesPlayed by remember { mutableIntStateOf(0) }
    var bestScore by remember { mutableIntStateOf(0) }
    var accuracy by remember { mutableIntStateOf(0) }
    var progressValue by remember { mutableFloatStateOf(0.1f) }

    val userEmail = firebaseAuth.currentUser?.email ?: "Usuario"
    val userName = userEmail
        .substringBefore("@")
        .replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase() else char.toString()
        }

    LaunchedEffect(Unit) {
        lastUnlockedLevel = progressRepository.getLastUnlockedLevel()
        gamesPlayed = progressRepository.getGamesPlayed()
        bestScore = progressRepository.getBestScore()
        accuracy = progressRepository.getAccuracyPercentage()
        progressValue = (lastUnlockedLevel.coerceIn(1, 10) / 10f)
    }

    val fondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFE3F2FD),
            Color(0xFFFFF3E0)
        )
    )

    val colorTitulo = Color(0xFF6A1B9A)
    val colorTexto = Color(0xFF1F1F1F)
    val colorSecundario = Color(0xFF616161)
    val colorBotonPrincipal = Color(0xFFFF7043)
    val colorBotonContinuar = Color(0xFF43A047)
    val colorBotonSalir = Color(0xFF546E7A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .verticalScroll(scrollState)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎒 MateKids",
            fontSize = 38.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorTitulo
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Aprender matemáticas también puede ser divertido 🧠✨",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = colorTexto
        )

        Spacer(modifier = Modifier.height(22.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "👋 ¡Hola, $userName!",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorTitulo
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Cuenta: $userEmail",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorSecundario
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Sigue practicando y avanza nivel por nivel. ¡Tú puedes! 🚀",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorTexto
                )
            }
        }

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
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "📈 Tu avance",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorTitulo
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Llegaste hasta el nivel $lastUnlockedLevel de 10",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorTexto
                )

                Spacer(modifier = Modifier.height(14.dp))

                LinearProgressIndicator(
                    progress = progressValue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(50)),
                    color = Color(0xFF42A5F5),
                    trackColor = Color(0xFFE3F2FD)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${(progressValue * 100).toInt()}% del recorrido completado",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorSecundario
                )

                Spacer(modifier = Modifier.height(18.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    StatCard(
                        title = "🎮 Partidas",
                        value = gamesPlayed.toString(),
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    StatCard(
                        title = "🏅 Mejor puntaje",
                        value = bestScore.toString(),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    StatCard(
                        title = "🎯 Precisión",
                        value = "$accuracy%",
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    StatCard(
                        title = "⭐ Nivel actual",
                        value = lastUnlockedLevel.toString(),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (lastUnlockedLevel > 1) {
            Button(
                onClick = {
                    navController.navigate("game/$lastUnlockedLevel") {
                        launchSingleTop = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorBotonContinuar,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "▶️ Continuar en nivel $lastUnlockedLevel",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
        }

        Button(
            onClick = {
                navController.navigate("game/1") {
                    launchSingleTop = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorBotonPrincipal,
                contentColor = Color.White
            )
        ) {
            Text(
                text = if (lastUnlockedLevel > 1) "🔄 Empezar desde nivel 1" else "🎮 Jugar",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = {
                firebaseAuth.signOut()
                navController.navigate("login") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorBotonSalir,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "🚪 Cerrar sesión",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF616161)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1F1F1F)
            )
        }
    }
}

