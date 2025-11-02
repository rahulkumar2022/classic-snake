package com.synergeticsciences.classicsnake.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.synergeticsciences.classicsnake.ui.screens.*

/**
 * Navigation graph for the app.
 */
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onPlayClick = { navController.navigate(Screen.Game.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onHowToPlayClick = { navController.navigate(Screen.HowToPlay.route) }
            )
        }
        
        composable(Screen.Game.route) {
            GameScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.HowToPlay.route) {
            HowToPlayScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

