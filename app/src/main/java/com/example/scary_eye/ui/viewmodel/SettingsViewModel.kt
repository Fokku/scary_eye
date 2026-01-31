package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.AppSettings
import com.example.scary_eye.data.model.EyeStyle
import com.example.scary_eye.data.model.Language
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for settings screen
 */
class SettingsViewModel : ViewModel() {
    
    private val _settings = MutableStateFlow(MockDataProvider.defaultSettings)
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()
    
    fun updateLanguage(language: Language) {
        _settings.value = _settings.value.copy(language = language)
        // In production, persist to DataStore
    }
    
    fun toggleDarkMode() {
        _settings.value = _settings.value.copy(isDarkMode = !_settings.value.isDarkMode)
    }
    
    fun toggleNotifications() {
        _settings.value = _settings.value.copy(
            notificationsEnabled = !_settings.value.notificationsEnabled
        )
    }
    
    fun toggleVoiceOutput() {
        _settings.value = _settings.value.copy(
            voiceOutputEnabled = !_settings.value.voiceOutputEnabled
        )
    }
    
    fun updateSpeechSpeed(speed: Float) {
        _settings.value = _settings.value.copy(speechSpeed = speed)
    }
    
    fun updateVoicePitch(pitch: Float) {
        _settings.value = _settings.value.copy(voicePitch = pitch)
    }
    
    fun toggleAutoDetectEyes() {
        _settings.value = _settings.value.copy(
            autoDetectEyes = !_settings.value.autoDetectEyes
        )
    }
    
    fun updateDetectionSensitivity(sensitivity: Float) {
        _settings.value = _settings.value.copy(detectionSensitivity = sensitivity)
    }
    
    fun updateEyeStyle(style: EyeStyle) {
        _settings.value = _settings.value.copy(eyeStyle = style)
    }
    
    fun resetToDefaults() {
        _settings.value = MockDataProvider.defaultSettings
    }
}
