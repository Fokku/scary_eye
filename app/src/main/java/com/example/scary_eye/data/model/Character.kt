package com.example.scary_eye.data.model

import java.util.UUID

/**
 * Represents an AI-generated character created from a detected object
 */
data class Character(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val personality: String,
    val objectType: String,
    val mood: Mood = Mood.NEUTRAL,
    val avatarEmoji: String = "👁️", // Placeholder for actual avatar
    val description: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val dialogueHistory: List<DialogueMessage> = emptyList()
)

/**
 * Character mood states
 */
enum class Mood {
    HAPPY,
    SAD,
    EXCITED,
    ANGRY,
    NEUTRAL,
    CURIOUS,
    SLEEPY
}

/**
 * Represents a single dialogue message in a conversation
 */
data class DialogueMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isFromCharacter: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * Pre-generated dialogue options for user to select
 */
data class DialogueOption(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val responseText: String // What the character will respond with
)
