package com.cristian.matekidsapps.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.cristian.matekidsapps.data.AuthRepository

class LoginViewModel : ViewModel() {

    private val authRepository = AuthRepository()

    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var errorMessage by mutableStateOf("")
    var successMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var isPasswordVisible by mutableStateOf(false)

    fun onEmailChange(newEmail: String) {
        email = newEmail
        clearMessages()
    }

    fun onPasswordChange(newPassword: String) {
        password = newPassword
        clearMessages()
    }

    fun togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible
    }

    private fun validateFields(): Boolean {
        return when {
            email.isBlank() -> {
                errorMessage = "El correo no puede estar vacío"
                false
            }
            password.isBlank() -> {
                errorMessage = "La contraseña no puede estar vacía"
                false
            }
            password.length < 6 -> {
                errorMessage = "La contraseña debe tener al menos 6 caracteres"
                false
            }
            else -> {
                errorMessage = ""
                true
            }
        }
    }

    fun loginUser(onSuccess: () -> Unit) {
        successMessage = ""

        if (!validateFields()) return

        isLoading = true

        authRepository.loginUser(email.trim(), password) { success, message ->
            isLoading = false

            if (success) {
                errorMessage = ""
                clearFields()
                clearMessages()
                onSuccess()
            } else {
                errorMessage = message ?: "Error al iniciar sesión"
            }
        }
    }

    fun registerUser(onSuccess: () -> Unit) {
        successMessage = ""

        if (!validateFields()) return

        isLoading = true

        authRepository.registerUser(email.trim(), password) { success, message ->
            isLoading = false

            if (success) {
                errorMessage = ""
                successMessage = "Usuario registrado correctamente"
                onSuccess()
            } else {
                errorMessage = message ?: "Error al registrar usuario"
            }
        }
    }

    fun clearMessages() {
        errorMessage = ""
        successMessage = ""
    }

    fun clearFields() {
        email = ""
        password = ""
        isPasswordVisible = false
    }

    fun resetLoginForm() {
        clearMessages()
        clearFields()
        isLoading = false
    }
}

