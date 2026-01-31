package com.example.scary_eye.data.model

import java.util.UUID

/**
 * Represents a quest that users can complete for rewards
 */
data class Quest(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val type: QuestType,
    val targetCount: Int,
    val currentProgress: Int = 0,
    val rewardStickerId: String? = null,
    val isCompleted: Boolean = false,
    val expiresAt: Long? = null // null for one-time quests
) {
    val progressPercentage: Float
        get() = if (targetCount > 0) currentProgress.toFloat() / targetCount else 0f
    
    val isExpired: Boolean
        get() = expiresAt?.let { System.currentTimeMillis() > it } ?: false
}

/**
 * Types of quests available
 */
enum class QuestType {
    DAILY,      // Resets every day
    WEEKLY,     // Resets every week
    ONE_TIME    // Permanent achievement
}

/**
 * Represents a user's streak for consecutive days of activity
 */
data class Streak(
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastActiveDate: Long = 0
)
