package com.example.scary_eye.data.model

import java.util.UUID

/**
 * Represents a collectible sticker reward
 */
data class Sticker(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val emoji: String, // Placeholder for actual sticker image
    val category: StickerCategory,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null,
    val rarity: StickerRarity = StickerRarity.COMMON
)

/**
 * Categories for organizing stickers
 */
enum class StickerCategory {
    OBJECTS,    // Stickers earned from object interactions
    QUESTS,     // Stickers earned from completing quests
    STREAKS,    // Stickers earned from maintaining streaks
    SPECIAL     // Limited or event stickers
}

/**
 * Rarity levels for stickers
 */
enum class StickerRarity {
    COMMON,
    UNCOMMON,
    RARE,
    EPIC,
    LEGENDARY
}
