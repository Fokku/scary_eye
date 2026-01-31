package com.example.scary_eye.data.model

/**
 * App-wide settings configuration
 */
data class AppSettings(
    // General settings
    val language: Language = Language.ENGLISH,
    val isDarkMode: Boolean = true,
    val notificationsEnabled: Boolean = true,
    
    // Voice settings
    val voiceOutputEnabled: Boolean = true,
    val speechSpeed: Float = 1.0f, // 0.5 to 2.0
    val voicePitch: Float = 1.0f,  // 0.5 to 2.0
    
    // AR settings
    val autoDetectEyes: Boolean = true,
    val detectionSensitivity: Float = 0.7f, // 0.0 to 1.0
    val eyeStyle: EyeStyle = EyeStyle.CUTE,
    
    // User preferences
    val hasCompletedOnboarding: Boolean = false,
    val lastSyncTime: Long = 0
)

/**
 * Supported languages
 */
enum class Language(val displayName: String, val code: String) {
    ENGLISH("English", "en"),
    CHINESE("中文", "zh"),
    MALAY("Bahasa Melayu", "ms"),
    TAMIL("தமிழ்", "ta")
}

/**
 * Eye style options - imported from DetectedObject
 */
// EyeStyle enum is defined in DetectedObject.kt
