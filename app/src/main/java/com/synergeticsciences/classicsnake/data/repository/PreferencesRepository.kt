package com.synergeticsciences.classicsnake.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.synergeticsciences.classicsnake.data.models.GameSpeed
import com.synergeticsciences.classicsnake.data.models.GridSize
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "game_preferences")

/**
 * Repository for managing game preferences and high score using DataStore.
 */
@Singleton
class PreferencesRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    
    private object PreferencesKeys {
        val HIGH_SCORE = intPreferencesKey("high_score")
        val GAME_SPEED = intPreferencesKey("game_speed")
        val GRID_SIZE = intPreferencesKey("grid_size")
        val WRAP_AROUND = booleanPreferencesKey("wrap_around")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val SHOW_CONTROLS = booleanPreferencesKey("show_controls")
        val FIRST_TIME = booleanPreferencesKey("first_time")
    }
    
    /**
     * Flow of high score.
     */
    val highScore: Flow<Int> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.HIGH_SCORE] ?: 0
        }
    
    /**
     * Flow of game speed.
     */
    val gameSpeed: Flow<GameSpeed> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val ordinal = preferences[PreferencesKeys.GAME_SPEED] ?: GameSpeed.NORMAL.ordinal
            GameSpeed.fromOrdinal(ordinal)
        }
    
    /**
     * Flow of grid size.
     */
    val gridSize: Flow<GridSize> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val ordinal = preferences[PreferencesKeys.GRID_SIZE] ?: GridSize.MEDIUM.ordinal
            GridSize.fromOrdinal(ordinal)
        }
    
    /**
     * Flow of wrap-around setting.
     */
    val wrapAround: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.WRAP_AROUND] ?: false
        }
    
    /**
     * Flow of sound enabled setting.
     */
    val soundEnabled: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.SOUND_ENABLED] ?: true
        }
    
    /**
     * Flow of vibration enabled setting.
     */
    val vibrationEnabled: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.VIBRATION_ENABLED] ?: true
        }
    
    /**
     * Flow of show controls setting.
     */
    val showControls: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.SHOW_CONTROLS] ?: true
        }
    
    /**
     * Flow of first time flag.
     */
    val isFirstTime: Flow<Boolean> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PreferencesKeys.FIRST_TIME] ?: true
        }
    
    /**
     * Updates the high score if the new score is higher.
     */
    suspend fun updateHighScore(score: Int) {
        context.dataStore.edit { preferences ->
            val currentHighScore = preferences[PreferencesKeys.HIGH_SCORE] ?: 0
            if (score > currentHighScore) {
                preferences[PreferencesKeys.HIGH_SCORE] = score
            }
        }
    }
    
    /**
     * Sets the game speed.
     */
    suspend fun setGameSpeed(speed: GameSpeed) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.GAME_SPEED] = speed.ordinal
        }
    }
    
    /**
     * Sets the grid size.
     */
    suspend fun setGridSize(size: GridSize) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.GRID_SIZE] = size.ordinal
        }
    }
    
    /**
     * Sets the wrap-around mode.
     */
    suspend fun setWrapAround(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.WRAP_AROUND] = enabled
        }
    }
    
    /**
     * Sets the sound enabled setting.
     */
    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.SOUND_ENABLED] = enabled
        }
    }
    
    /**
     * Sets the vibration enabled setting.
     */
    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.VIBRATION_ENABLED] = enabled
        }
    }
    
    /**
     * Sets the show controls setting.
     */
    suspend fun setShowControls(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.SHOW_CONTROLS] = enabled
        }
    }
    
    /**
     * Marks that the user has seen the first-time tutorial.
     */
    suspend fun setNotFirstTime() {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.FIRST_TIME] = false
        }
    }
}

