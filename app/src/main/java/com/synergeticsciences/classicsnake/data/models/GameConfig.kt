package com.synergeticsciences.classicsnake.data.models

/**
 * Configuration for the game.
 */
data class GameConfig(
    val gridWidth: Int = 20,
    val gridHeight: Int = 20,
    val speed: GameSpeed = GameSpeed.NORMAL,
    val wrapAroundEnabled: Boolean = false,
    val pointsPerFood: Int = 10,
    val speedIncreaseEnabled: Boolean = false
)

/**
 * Predefined game speed levels.
 */
enum class GameSpeed(val tickIntervalMs: Long, val displayName: String) {
    EASY(200L, "Easy"),
    NORMAL(150L, "Normal"),
    HARD(100L, "Hard");
    
    companion object {
        fun fromOrdinal(ordinal: Int): GameSpeed {
            return values().getOrNull(ordinal) ?: NORMAL
        }
    }
}

/**
 * Grid size presets.
 */
enum class GridSize(val width: Int, val height: Int, val displayName: String) {
    SMALL(15, 15, "Small"),
    MEDIUM(20, 20, "Medium"),
    LARGE(25, 25, "Large");
    
    companion object {
        fun fromOrdinal(ordinal: Int): GridSize {
            return values().getOrNull(ordinal) ?: MEDIUM
        }
    }
}

