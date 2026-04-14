package com.cristian.matekidsapps.data

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

class AuthRepository {

    private val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun loginUser(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, mapFirebaseError(task.exception, isLogin = true))
                }
            }
    }

    fun registerUser(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true, null)
                } else {
                    onResult(false, mapFirebaseError(task.exception, isLogin = false))
                }
            }
    }

    private fun mapFirebaseError(exception: Exception?, isLogin: Boolean): String {
        return when (exception) {
            is FirebaseAuthInvalidCredentialsException -> {
                if (isLogin) {
                    "Correo o contraseña incorrectos"
                } else {
                    "El correo no es válido"
                }
            }
            is FirebaseAuthInvalidUserException -> "No existe una cuenta con ese correo"
            is FirebaseAuthUserCollisionException -> "Ese correo ya está registrado"
            is FirebaseAuthWeakPasswordException -> "La contraseña es muy débil. Usa al menos 6 caracteres"
            is FirebaseNetworkException -> "Revisa tu conexión a internet"
            is FirebaseTooManyRequestsException -> "Demasiados intentos. Intenta más tarde"
            else -> {
                if (isLogin) {
                    "No se pudo iniciar sesión"
                } else {
                    "No se pudo registrar el usuario"
                }
            }
        }
    }
}
