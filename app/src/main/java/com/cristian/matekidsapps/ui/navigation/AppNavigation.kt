package com.cristian.matekidsapps.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cristian.matekidsapps.ui.screens.game.GameScreen
import com.cristian.matekidsapps.ui.screens.home.HomeScreen
import com.cristian.matekidsapps.ui.screens.login.LoginScreen
import com.cristian.matekidsapps.ui.screens.login.RegisterScreen
import com.cristian.matekidsapps.ui.screens.result.ResultScreen
import com.google.firebase.auth.FirebaseAuth

private object AppRoutes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val GAME = "game/{level}"
    const val RESULT = "result/{score}/{total}/{level}/{passed}/{isLast}"

    fun game(level: Int): String = "game/$level"

    fun result(
        score: Int,
        total: Int,
        level: Int,
        passed: Boolean,
        isLast: Boolean
    ): String {
        val passedValue = if (passed) 1 else 0
        val isLastValue = if (isLast) 1 else 0
        return "result/$score/$total/$level/$passedValue/$isLastValue"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val firebaseAuth = remember { FirebaseAuth.getInstance() }

    val startDestination = if (firebaseAuth.currentUser != null) {
        AppRoutes.HOME
    } else {
        AppRoutes.LOGIN
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(AppRoutes.LOGIN) {
            LoginScreen(navController = navController)
        }

        composable(AppRoutes.REGISTER) {
            RegisterScreen(navController = navController)
        }

        composable(AppRoutes.HOME) {
            HomeScreen(navController = navController)
        }

        composable(
            route = AppRoutes.GAME,
            arguments = listOf(
                navArgument("level") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val level = backStackEntry.arguments?.getInt("level") ?: 1

            GameScreen(
                navController = navController,
                level = level
            )
        }

        composable(
            route = AppRoutes.RESULT,
            arguments = listOf(
                navArgument("score") { type = NavType.IntType },
                navArgument("total") { type = NavType.IntType },
                navArgument("level") { type = NavType.IntType },
                navArgument("passed") { type = NavType.IntType },
                navArgument("isLast") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            val total = backStackEntry.arguments?.getInt("total") ?: 0
            val level = backStackEntry.arguments?.getInt("level") ?: 1
            val passedLevel = (backStackEntry.arguments?.getInt("passed") ?: 0) == 1
            val isLastLevel = (backStackEntry.arguments?.getInt("isLast") ?: 0) == 1

            ResultScreen(
                navController = navController,
                score = score,
                total = total,
                level = level,
                passedLevel = passedLevel,
                isLastLevel = isLastLevel
            )
        }
    }
}
