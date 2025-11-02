package com.synergeticsciences.classicsnake.game

import com.synergeticsciences.classicsnake.data.models.*
import kotlin.random.Random

/**
 * Pure Kotlin game engine for Snake game.
 * Contains all game logic in a deterministic, testable way with no Android dependencies.
 */
class GameEngine(private val config: GameConfig) {
    
    private var snake: MutableList<Position> = mutableListOf()
    private var food: Position = Position(0, 0)
    private var currentDirection: Direction = Direction.RIGHT
    private var pendingDirection: Direction? = null
    private var score: Int = 0
    private var state: GameState = GameState.IDLE
    
    init {
        reset()
    }
    
    /**
     * Resets the game to initial state.
     */
    fun reset() {
        val centerX = config.gridWidth / 2
        val centerY = config.gridHeight / 2
        
        // Initialize snake with 3 segments in the center
        snake = mutableListOf(
            Position(centerX, centerY),
            Position(centerX - 1, centerY),
            Position(centerX - 2, centerY)
        )
        
        currentDirection = Direction.RIGHT
        pendingDirection = null
        score = 0
        state = GameState.IDLE
        
        spawnFood()
    }
    
    /**
     * Starts or resumes the game.
     */
    fun start() {
        if (state == GameState.IDLE || state == GameState.PAUSED) {
            state = GameState.RUNNING
        }
    }
    
    /**
     * Pauses the game.
     */
    fun pause() {
        if (state == GameState.RUNNING) {
            state = GameState.PAUSED
        }
    }
    
    /**
     * Changes the snake's direction.
     * Validates that the new direction is not opposite to current direction.
     * 
     * @param newDirection The new direction to move
     * @return true if direction was changed, false if invalid
     */
    fun changeDirection(newDirection: Direction): Boolean {
        // Can't reverse direction
        if (currentDirection.isOpposite(newDirection)) {
            return false
        }
        
        // Queue the direction for next tick to prevent multiple direction changes in one tick
        pendingDirection = newDirection
        return true
    }
    
    /**
     * Advances the game by one tick.
     * This is the main game loop logic.
     * 
     * @return The current game state after the tick
     */
    fun tick(): SnakeGameData {
        if (state != GameState.RUNNING) {
            return getCurrentState()
        }
        
        // Apply pending direction change
        pendingDirection?.let {
            currentDirection = it
            pendingDirection = null
        }
        
        // Calculate new head position
        val head = snake.first()
        var newHead = head + currentDirection.delta
        
        // Handle wrap-around or collision with walls
        if (config.wrapAroundEnabled) {
            newHead = newHead.wrap(config.gridWidth, config.gridHeight)
        } else {
            // Check wall collision
            if (newHead.x < 0 || newHead.x >= config.gridWidth ||
                newHead.y < 0 || newHead.y >= config.gridHeight) {
                state = GameState.GAME_OVER
                return getCurrentState()
            }
        }
        
        // Check self-collision
        if (snake.contains(newHead)) {
            state = GameState.GAME_OVER
            return getCurrentState()
        }
        
        // Move snake
        snake.add(0, newHead)
        
        // Check food collision
        val ateFood = newHead == food
        if (ateFood) {
            score += config.pointsPerFood
            spawnFood()
            // Snake grows (don't remove tail)
        } else {
            // Remove tail (snake doesn't grow)
            snake.removeAt(snake.lastIndex)
        }
        
        return getCurrentState()
    }
    
    /**
     * Spawns food at a random empty position on the grid.
     */
    private fun spawnFood() {
        val emptyCells = mutableListOf<Position>()
        
        for (x in 0 until config.gridWidth) {
            for (y in 0 until config.gridHeight) {
                val pos = Position(x, y)
                if (!snake.contains(pos)) {
                    emptyCells.add(pos)
                }
            }
        }
        
        if (emptyCells.isEmpty()) {
            // Grid is full - game won (extremely rare)
            state = GameState.GAME_OVER
            food = Position(-1, -1)
        } else {
            food = emptyCells[Random.nextInt(emptyCells.size)]
        }
    }
    
    /**
     * Returns the current game state as an immutable snapshot.
     */
    fun getCurrentState(): SnakeGameData {
        return SnakeGameData(
            snake = snake.toList(),
            food = food,
            direction = currentDirection,
            score = score,
            state = state,
            gridWidth = config.gridWidth,
            gridHeight = config.gridHeight
        )
    }
    
    /**
     * Checks if there's a collision at the given position.
     */
    fun isCollision(position: Position): Boolean {
        // Wall collision (if wrap-around is disabled)
        if (!config.wrapAroundEnabled) {
            if (position.x < 0 || position.x >= config.gridWidth ||
                position.y < 0 || position.y >= config.gridHeight) {
                return true
            }
        }
        
        // Self collision
        return snake.contains(position)
    }
    
    /**
     * Gets the current score.
     */
    fun getScore(): Int = score
    
    /**
     * Gets the current game state.
     */
    fun getState(): GameState = state
    
    /**
     * Gets the snake length.
     */
    fun getSnakeLength(): Int = snake.size
}

