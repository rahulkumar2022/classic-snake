package com.synergeticsciences.classicsnake.utils

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages sound effects and haptic feedback for the game.
 */
@Singleton
class SoundManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    
    private val soundPool: SoundPool
    private val vibrator: Vibrator
    
    private var soundEnabled = true
    private var vibrationEnabled = true
    
    // Sound IDs would be loaded here if we had sound files
    // For now, we'll use simple vibration patterns as feedback
    
    init {
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        
        soundPool = SoundPool.Builder()
            .setMaxStreams(3)
            .setAudioAttributes(audioAttributes)
            .build()
        
        vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }
    
    /**
     * Enables or disables sound effects.
     */
    fun setSoundEnabled(enabled: Boolean) {
        soundEnabled = enabled
    }
    
    /**
     * Enables or disables vibration.
     */
    fun setVibrationEnabled(enabled: Boolean) {
        vibrationEnabled = enabled
    }
    
    /**
     * Plays a sound/haptic feedback when food is eaten.
     */
    fun playEatSound() {
        if (vibrationEnabled) {
            vibrateShort()
        }
        // If we had sound files, we'd play them here
        // soundPool.play(eatSoundId, 1f, 1f, 1, 0, 1f)
    }
    
    /**
     * Plays a sound/haptic feedback when game is over.
     */
    fun playGameOverSound() {
        if (vibrationEnabled) {
            vibrateLong()
        }
        // soundPool.play(gameOverSoundId, 1f, 1f, 1, 0, 1f)
    }
    
    /**
     * Plays a sound/haptic feedback for button clicks.
     */
    fun playClickSound() {
        if (vibrationEnabled) {
            vibrateShort()
        }
        // soundPool.play(clickSoundId, 1f, 1f, 1, 0, 1f)
    }
    
    /**
     * Short vibration for quick feedback.
     */
    private fun vibrateShort() {
        if (!vibrationEnabled) return
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(50)
        }
    }
    
    /**
     * Longer vibration for significant events.
     */
    private fun vibrateLong() {
        if (!vibrationEnabled) return
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createWaveform(
                    longArrayOf(0, 100, 50, 100),
                    intArrayOf(0, VibrationEffect.DEFAULT_AMPLITUDE, 0, VibrationEffect.DEFAULT_AMPLITUDE),
                    -1
                )
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(longArrayOf(0, 100, 50, 100), -1)
        }
    }
    
    /**
     * Releases resources.
     */
    fun release() {
        soundPool.release()
    }
}

