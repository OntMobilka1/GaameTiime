package com.example.gaametiime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gaametiime.presentation.circlegame.CircleScreen
import com.example.gaametiime.presentation.combatinfo.CombatInfoScreen
import com.example.gaametiime.presentation.discover.DiscoverScreen
import com.example.gaametiime.presentation.landing.LandingScreen
import com.example.gaametiime.presentation.signin.SignInScreen
import com.example.gaametiime.presentation.signup.SignUpScreen
import com.example.gaametiime.presentation.splash.SplashScreen
import com.example.gaametiime.presentation.ui.theme.GaameTiimeTheme

/**
 * Класс для запуска основного активити
 *
 * Дата: 23.12.2026
 *
 * Участник Даня
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GaameTiimeTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = Splash) {
                    composable<Splash> {
                        SplashScreen(
                            onNext = { navController.navigate(Landing) },
                            onOnBoard = { navController.navigate(SignUp) }
                        )
                    }
                    composable<SignUp> {
                        SignUpScreen(
                            onSignIn = { navController.navigate(SignIn) },
                            onNext = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                    composable<SignIn> {
                        SignInScreen(
                            onNext = {
                                navController.navigate(Landing) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            },
                            onSignUp = { navController.navigate(SignUp) }
                        )
                    }
                    composable<Landing> {
                        LandingScreen(
                            onStatisticClick = {},
                            onDiscoverClick = { navController.navigate(Discover) },
                            onChatClick = {},
                            onProfileClick = {},
                            onScheduleClick = {}
                        )
                    }
                    composable<Discover> {
                        DiscoverScreen(
                            onGameClick = { gameId ->
                                navController.navigate(CombatInfo(gameId = gameId))
                            },
                            onStatisticClick = {},
                            onDiscoverClick = {},
                            onChatClick = {},
                            onProfileClick = {},
                            onScheduleClick = {},
                            backClick = { navController.popBackStack() }
                        )
                    }

                    composable<CombatInfo> {
                        CombatInfoScreen(
                            backClick = { navController.popBackStack() },
                            onGameStartClick = { gameId ->
                                navController.navigate(CircleGame(gameId = gameId))
                            }
                        )
                    }

                    composable<CircleGame> {
                        CircleScreen(
                            onDiscoverClick = {
                                navController.navigate(Discover) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

