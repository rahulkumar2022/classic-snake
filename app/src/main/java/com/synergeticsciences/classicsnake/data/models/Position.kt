package com.synergeticsciences.classicsnake.data.models

/**
 * Represents a position on the game grid.
 * @param x Horizontal coordinate (0-based)
 * @param y Vertical coordinate (0-based)
 */
data class Position(val x: Int, val y: Int) {
    operator fun plus(other: Position) = Position(x + other.x, y + other.y)
    
    fun wrap(gridWidth: Int, gridHeight: Int): Position {
        val wrappedX = when {
            x < 0 -> gridWidth - 1
            x >= gridWidth -> 0
            else -> x
        }
        val wrappedY = when {
            y < 0 -> gridHeight - 1
            y >= gridHeight -> 0
            else -> y
        }
        return Position(wrappedX, wrappedY)
    }
}

