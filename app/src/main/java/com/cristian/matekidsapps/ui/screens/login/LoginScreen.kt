
package com.cristian.matekidsapps.ui.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.cristian.matekidsapps.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    loginViewModel: LoginViewModel = viewModel()
) {
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        loginViewModel.clearFields()
        loginViewModel.clearMessages()
    }

    val fondoPantalla = Color(0xFFE3F2FD)
    val colorTitulo = Color(0xFF6A1B9A)
    val colorTexto = Color(0xFF1F1F1F)
    val colorBorde = Color(0xFF42A5F5)
    val colorBotonEntrar = Color(0xFFFF7043)
    val colorBotonRegistro = Color(0xFF66BB6A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoPantalla)
            .verticalScroll(scrollState)
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "🎒 MateKids",
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorTitulo
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¡Aprender matemáticas puede ser divertido!",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = colorTexto
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Inicia sesión para seguir jugando 🚀",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorTitulo
                )

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = loginViewModel.email,
                    onValueChange = { loginViewModel.onEmailChange(it) },
                    label = {
                        Text(
                            text = "Correo 📧",
                            color = colorTexto
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colorTexto,
                        unfocusedTextColor = colorTexto,
                        cursorColor = colorTitulo,
                        focusedBorderColor = colorBorde,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = colorTexto,
                        unfocusedLabelColor = colorTexto,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = loginViewModel.password,
                    onValueChange = { loginViewModel.onPasswordChange(it) },
                    label = {
                        Text(
                            text = "Contraseña 🔒",
                            color = colorTexto
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    visualTransformation = if (loginViewModel.isPasswordVisible) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    trailingIcon = {
                        IconButton(onClick = { loginViewModel.togglePasswordVisibility() }) {
                            Text(
                                text = if (loginViewModel.isPasswordVisible) "🙈" else "👁️",
                                fontSize = 20.sp
                            )
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colorTexto,
                        unfocusedTextColor = colorTexto,
                        cursorColor = colorTitulo,
                        focusedBorderColor = colorBorde,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = colorTexto,
                        unfocusedLabelColor = colorTexto,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                if (loginViewModel.errorMessage.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "⚠️ ${loginViewModel.errorMessage}",
                        color = Color(0xFFC62828),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (loginViewModel.isLoading) {
            CircularProgressIndicator(color = colorBotonEntrar)
        } else {
            Button(
                onClick = {
                    loginViewModel.loginUser {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorBotonEntrar,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Entrar 🚀",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                loginViewModel.clearFields()
                loginViewModel.clearMessages()
                navController.navigate("register")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorBotonRegistro,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Crear cuenta ✨",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

