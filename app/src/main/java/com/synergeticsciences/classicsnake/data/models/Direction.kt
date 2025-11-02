package com.synergeticsciences.classicsnake.data.models

/**
 * Represents the direction of snake movement.
 */
enum class Direction(val delta: Position) {
    UP(Position(0, -1)),
    DOWN(Position(0, 1)),
    LEFT(Position(-1, 0)),
    RIGHT(Position(1, 0));
    
    /**
     * Returns true if changing from this direction to [newDirection] would be a 180° turn.
     */
    fun isOpposite(newDirection: Direction): Boolean {
        return when (this) {
            UP -> newDirection == DOWN
            DOWN -> newDirection == UP
            LEFT -> newDirection == RIGHT
            RIGHT -> newDirection == LEFT
        }
    }
}

