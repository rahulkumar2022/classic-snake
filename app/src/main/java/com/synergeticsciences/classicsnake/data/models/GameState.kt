package com.synergeticsciences.classicsnake.data.models

/**
 * Represents the current state of the game.
 */
enum class GameState {
    IDLE,       // Not started yet
    RUNNING,    // Game in progress
    PAUSED,     // Game paused
    GAME_OVER   // Game ended
}

