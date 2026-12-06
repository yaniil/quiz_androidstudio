package com.example.projet_quiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projet_quiz.data.scores.ScoresScreen
import com.example.projet_quiz.ui.home.HomeScreen
import com.example.projet_quiz.ui.notifications.NotificationPermissionRequester
import com.example.projet_quiz.ui.quiz.QuizScreen
import com.example.projet_quiz.ui.quiz.QuizSetupScreen
import com.example.projet_quiz.ui.settings.SettingsScreen
import com.example.projet_quiz.ui.theme.Projet_quizTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NotificationPermissionRequester()
            Projet_quizTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("home") {
                            HomeScreen(
                                onPlayClick = { navController.navigate("quiz_setup") },
                                onScoresClick = { navController.navigate("scores") },
                                onSettingsClick = { navController.navigate("settings") }
                            )
                        }

                        composable("scores") {
                            ScoresScreen(onBack = { navController.popBackStack() })
                        }

                        composable("settings") {
                            SettingsScreen(onBack = { navController.popBackStack() })
                        }

                        composable("quiz_setup") {
                            QuizSetupScreen(
                                onStartQuiz = { type, difficulty ->
                                    navController.navigate("quiz/$type/$difficulty")
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("quiz/{type}/{difficulty}") { backStackEntry ->
                            val rawType = backStackEntry.arguments?.getString("type") ?: "capitale"
                            val type = when (rawType) {
                                "capitale", "population", "superficie" -> rawType
                                else -> "capitale"
                            }

                            val difficulty = backStackEntry.arguments
                                ?.getString("difficulty")
                                ?.toIntOrNull()
                                ?.coerceIn(1, 3)
                                ?: 1

                            QuizScreen(
                                type = type,
                                difficulty = difficulty,
                                onBack = {

                                    navController.popBackStack("home", inclusive = false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
