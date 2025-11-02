package com.synergeticsciences.classicsnake.data.models

/**
 * Immutable snapshot of the complete game state.
 * This is what the GameEngine returns after each tick.
 */
data class SnakeGameData(
    val snake: List<Position>,
    val food: Position,
    val direction: Direction,
    val score: Int,
    val state: GameState,
    val gridWidth: Int,
    val gridHeight: Int
)

