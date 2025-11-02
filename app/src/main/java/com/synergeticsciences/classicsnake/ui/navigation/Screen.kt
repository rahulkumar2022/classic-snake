package com.synergeticsciences.classicsnake.ui.navigation

/**
 * Sealed class representing all screens in the app.
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Game : Screen("game")
    object Settings : Screen("settings")
    object HowToPlay : Screen("how_to_play")
}

