package com.synergeticsciences.classicsnake.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.synergeticsciences.classicsnake.data.models.GameSpeed
import com.synergeticsciences.classicsnake.data.models.GridSize
import com.synergeticsciences.classicsnake.data.repository.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI state for settings screen.
 */
data class SettingsUiState(
    val gameSpeed: GameSpeed = GameSpeed.NORMAL,
    val gridSize: GridSize = GridSize.MEDIUM,
    val wrapAround: Boolean = false,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val showControls: Boolean = true
)

/**
 * ViewModel for the Settings screen.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {
    
    val uiState: StateFlow<SettingsUiState> = combine(
        preferencesRepository.gameSpeed,
        preferencesRepository.gridSize,
        preferencesRepository.wrapAround,
        preferencesRepository.soundEnabled,
        preferencesRepository.vibrationEnabled,
        preferencesRepository.showControls
    ) { flows: Array<*> ->
        val speed = flows[0] as GameSpeed
        val size = flows[1] as GridSize
        val wrap = flows[2] as Boolean
        val sound = flows[3] as Boolean
        val vibration = flows[4] as Boolean
        val controls = flows[5] as Boolean
        
        SettingsUiState(
            gameSpeed = speed,
            gridSize = size,
            wrapAround = wrap,
            soundEnabled = sound,
            vibrationEnabled = vibration,
            showControls = controls
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SettingsUiState()
    )
    
    fun setGameSpeed(speed: GameSpeed) {
        viewModelScope.launch {
            preferencesRepository.setGameSpeed(speed)
        }
    }
    
    fun setGridSize(size: GridSize) {
        viewModelScope.launch {
            preferencesRepository.setGridSize(size)
        }
    }
    
    fun setWrapAround(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setWrapAround(enabled)
        }
    }
    
    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setSoundEnabled(enabled)
        }
    }
    
    fun setVibrationEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setVibrationEnabled(enabled)
        }
    }
    
    fun setShowControls(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setShowControls(enabled)
        }
    }
}

