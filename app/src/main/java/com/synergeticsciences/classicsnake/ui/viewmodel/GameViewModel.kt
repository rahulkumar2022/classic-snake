package com.synergeticsciences.classicsnake.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.synergeticsciences.classicsnake.data.models.*
import com.synergeticsciences.classicsnake.data.repository.PreferencesRepository
import com.synergeticsciences.classicsnake.game.GameEngine
import com.synergeticsciences.classicsnake.utils.SoundManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI state for the game screen.
 */
data class GameUiState(
    val gameData: SnakeGameData? = null,
    val highScore: Int = 0,
    val isNewHighScore: Boolean = false,
    val showControls: Boolean = true,
    val config: GameConfig = GameConfig()
)

/**
 * ViewModel for the Snake game.
 * Manages game loop, state, and user interactions.
 */
@HiltViewModel
class GameViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository,
    private val soundManager: SoundManager
) : ViewModel() {
    
    private var gameEngine: GameEngine? = null
    private var gameLoopJob: Job? = null
    private var currentTickInterval = GameSpeed.NORMAL.tickIntervalMs
    
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()
    
    private var previousScore = 0
    
    init {
        // Load preferences and initialize game
        viewModelScope.launch {
            combine(
                preferencesRepository.highScore,
                preferencesRepository.gameSpeed,
                preferencesRepository.gridSize,
                preferencesRepository.wrapAround,
                preferencesRepository.soundEnabled,
                preferencesRepository.vibrationEnabled,
                preferencesRepository.showControls
            ) { flows: Array<*> ->
                val highScore = flows[0] as Int
                val speed = flows[1] as GameSpeed
                val gridSize = flows[2] as GridSize
                val wrapAround = flows[3] as Boolean
                val soundEnabled = flows[4] as Boolean
                val vibrationEnabled = flows[5] as Boolean
                val showControls = flows[6] as Boolean
                
                soundManager.setSoundEnabled(soundEnabled)
                soundManager.setVibrationEnabled(vibrationEnabled)
                
                val config = GameConfig(
                    gridWidth = gridSize.width,
                    gridHeight = gridSize.height,
                    speed = speed,
                    wrapAroundEnabled = wrapAround
                )
                
                GameUiState(
                    highScore = highScore,
                    showControls = showControls,
                    config = config
                )
            }.collect { state ->
                _uiState.value = state
                
                // Reinitialize game engine if config changed
                if (gameEngine == null || 
                    gameEngine!!.getCurrentState().gridWidth != state.config.gridWidth ||
                    gameEngine!!.getCurrentState().gridHeight != state.config.gridHeight) {
                    initializeGame(state.config)
                }
                
                currentTickInterval = state.config.speed.tickIntervalMs
            }
        }
    }
    
    /**
     * Initializes the game with the given configuration.
     */
    private fun initializeGame(config: GameConfig) {
        gameEngine = GameEngine(config)
        _uiState.update { it.copy(gameData = gameEngine?.getCurrentState()) }
    }
    
    /**
     * Starts the game.
     */
    fun startGame() {
        gameEngine?.start()
        previousScore = 0
        _uiState.update { it.copy(isNewHighScore = false) }
        startGameLoop()
    }
    
    /**
     * Resets and starts a new game.
     */
    fun resetGame() {
        gameLoopJob?.cancel()
        gameEngine?.reset()
        previousScore = 0
        _uiState.update { it.copy(gameData = gameEngine?.getCurrentState(), isNewHighScore = false) }
        startGame()
    }
    
    /**
     * Pauses the game.
     */
    fun pauseGame() {
        gameEngine?.pause()
        gameLoopJob?.cancel()
        _uiState.update { it.copy(gameData = gameEngine?.getCurrentState()) }
    }
    
    /**
     * Resumes the game.
     */
    fun resumeGame() {
        gameEngine?.start()
        startGameLoop()
    }
    
    /**
     * Changes the snake's direction.
     */
    fun changeDirection(direction: Direction) {
        gameEngine?.changeDirection(direction)
    }
    
    /**
     * Starts the game loop coroutine.
     */
    private fun startGameLoop() {
        gameLoopJob?.cancel()
        gameLoopJob = viewModelScope.launch {
            while (gameEngine?.getState() == GameState.RUNNING) {
                val gameData = gameEngine?.tick()
                
                // Check if food was eaten
                if (gameData != null && gameData.score > previousScore) {
                    soundManager.playEatSound()
                    previousScore = gameData.score
                }
                
                // Check if game is over
                if (gameData?.state == GameState.GAME_OVER) {
                    soundManager.playGameOverSound()
                    handleGameOver(gameData.score)
                }
                
                _uiState.update { it.copy(gameData = gameData) }
                
                delay(currentTickInterval)
            }
        }
    }
    
    /**
     * Handles game over logic.
     */
    private fun handleGameOver(finalScore: Int) {
        viewModelScope.launch {
            val currentHighScore = _uiState.value.highScore
            if (finalScore > currentHighScore) {
                preferencesRepository.updateHighScore(finalScore)
                _uiState.update { it.copy(isNewHighScore = true) }
            }
        }
    }
    
    /**
     * Gets a shareable score message.
     */
    fun getShareMessage(): String {
        val score = gameEngine?.getScore() ?: 0
        val highScore = _uiState.value.highScore
        return "I scored $score in Classic Snake! High score: $highScore. Can you beat it?"
    }
    
    override fun onCleared() {
        super.onCleared()
        gameLoopJob?.cancel()
    }
}

