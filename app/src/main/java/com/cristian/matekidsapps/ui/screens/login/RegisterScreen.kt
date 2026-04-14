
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
fun RegisterScreen(
    navController: NavController,
    loginViewModel: LoginViewModel = viewModel()
) {
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        loginViewModel.clearFields()
        loginViewModel.clearMessages()
    }

    val fondoPantalla = Color(0xFFFFF3E0)
    val colorTitulo = Color(0xFF6A1B9A)
    val colorTexto = Color(0xFF1F1F1F)
    val colorBorde = Color(0xFFFF9800)
    val colorBotonRegistro = Color(0xFF43A047)
    val colorBotonVolver = Color(0xFF42A5F5)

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
            text = "🌟 Crear cuenta",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorTitulo
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¡Comienza tu aventura matemática!",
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
                    text = "Regístrate para empezar a jugar 🎉",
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

                if (loginViewModel.successMessage.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "✅ ${loginViewModel.successMessage}",
                        color = Color(0xFF2E7D32),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (loginViewModel.isLoading) {
            CircularProgressIndicator(color = colorBotonRegistro)
        } else {
            Button(
                onClick = {
                    loginViewModel.registerUser {
                        loginViewModel.clearFields()
                        loginViewModel.clearMessages()
                        navController.navigate("home") {
                            popUpTo("register") { inclusive = true }
                            launchSingleTop = true
                        }
                    }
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
                    text = "Registrarse 🎉",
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
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorBotonVolver,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Volver 👈",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}


