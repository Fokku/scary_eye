package com.example.scary_eye.data

import com.example.scary_eye.data.model.*

/**
 * Provides mock data for UI development and testing
 */
object MockDataProvider {
    
    val sampleCharacters = listOf(
        Character(
            id = "char_1",
            name = "Cuppa Joe",
            personality = "Warm and energetic, loves morning conversations",
            objectType = "Coffee Mug",
            mood = Mood.EXCITED,
            avatarEmoji = "☕",
            description = "A cheerful coffee mug who's always ready to perk up your day!",
            isFavorite = true
        ),
        Character(
            id = "char_2",
            name = "Lampy",
            personality = "Thoughtful and wise, illuminates great ideas",
            objectType = "Desk Lamp",
            mood = Mood.CURIOUS,
            avatarEmoji = "💡",
            description = "A bright desk lamp who loves shedding light on mysteries."
        ),
        Character(
            id = "char_3",
            name = "Planty",
            personality = "Calm and nurturing, grows on you",
            objectType = "Potted Plant",
            mood = Mood.HAPPY,
            avatarEmoji = "🌱",
            description = "A peaceful plant who enjoys sunlight and good conversations.",
            isFavorite = true
        ),
        Character(
            id = "char_4",
            name = "Sir Clicks",
            personality = "Quick and efficient, always clicking away",
            objectType = "Computer Mouse",
            mood = Mood.NEUTRAL,
            avatarEmoji = "🖱️",
            description = "A tech-savvy mouse who knows all the shortcuts."
        ),
        Character(
            id = "char_5",
            name = "Booky",
            personality = "Knowledgeable and storytelling",
            objectType = "Book",
            mood = Mood.CURIOUS,
            avatarEmoji = "📚",
            description = "A well-read book full of stories and wisdom."
        ),
        Character(
            id = "char_6",
            name = "Chairlie",
            personality = "Supportive and comfortable",
            objectType = "Chair",
            mood = Mood.HAPPY,
            avatarEmoji = "🪑",
            description = "A supportive chair who's always got your back."
        )
    )
    
    val sampleDetectedObjects = listOf(
        DetectedObject(
            id = "obj_1",
            label = "coffee mug",
            confidence = 0.95f,
            boundingBox = BoundingBox(0.2f, 0.3f, 0.4f, 0.5f),
            eyeStyle = EyeStyle.CUTE
        ),
        DetectedObject(
            id = "obj_2",
            label = "book",
            confidence = 0.88f,
            boundingBox = BoundingBox(0.5f, 0.4f, 0.8f, 0.7f),
            eyeStyle = EyeStyle.CARTOON
        ),
        DetectedObject(
            id = "obj_3",
            label = "plant",
            confidence = 0.92f,
            boundingBox = BoundingBox(0.1f, 0.6f, 0.35f, 0.9f),
            eyeStyle = EyeStyle.CUTE
        )
    )
    
    val sampleQuests = listOf(
        Quest(
            id = "quest_daily_1",
            title = "Meet New Friends",
            description = "Discover and interact with 3 new objects today",
            type = QuestType.DAILY,
            targetCount = 3,
            currentProgress = 1,
            rewardStickerId = "sticker_star"
        ),
        Quest(
            id = "quest_daily_2",
            title = "Chatterbox",
            description = "Have 5 conversations with characters",
            type = QuestType.DAILY,
            targetCount = 5,
            currentProgress = 3
        ),
        Quest(
            id = "quest_weekly_1",
            title = "Explorer",
            description = "Discover 10 different object types this week",
            type = QuestType.WEEKLY,
            targetCount = 10,
            currentProgress = 4
        ),
        Quest(
            id = "quest_achievement_1",
            title = "First Contact",
            description = "Talk to your first character",
            type = QuestType.ONE_TIME,
            targetCount = 1,
            currentProgress = 1,
            isCompleted = true
        )
    )
    
    val sampleStickers = listOf(
        Sticker(
            id = "sticker_1",
            name = "First Friend",
            description = "Met your first character",
            emoji = "⭐",
            category = StickerCategory.OBJECTS,
            isUnlocked = true,
            rarity = StickerRarity.COMMON
        ),
        Sticker(
            id = "sticker_2",
            name = "Coffee Lover",
            description = "Talked to a coffee mug",
            emoji = "☕",
            category = StickerCategory.OBJECTS,
            isUnlocked = true,
            rarity = StickerRarity.COMMON
        ),
        Sticker(
            id = "sticker_3",
            name = "Bookworm",
            description = "Discovered 5 books",
            emoji = "📖",
            category = StickerCategory.OBJECTS,
            isUnlocked = false,
            rarity = StickerRarity.UNCOMMON
        ),
        Sticker(
            id = "sticker_4",
            name = "Explorer",
            description = "Found 10 different objects",
            emoji = "🔍",
            category = StickerCategory.QUESTS,
            isUnlocked = false,
            rarity = StickerRarity.RARE
        ),
        Sticker(
            id = "sticker_5",
            name = "Week Warrior",
            description = "7-day streak",
            emoji = "🔥",
            category = StickerCategory.STREAKS,
            isUnlocked = false,
            rarity = StickerRarity.EPIC
        ),
        Sticker(
            id = "sticker_6",
            name = "Legend",
            description = "30-day streak",
            emoji = "👑",
            category = StickerCategory.STREAKS,
            isUnlocked = false,
            rarity = StickerRarity.LEGENDARY
        )
    )
    
    val sampleGalleryItems = listOf(
        GalleryItem(
            id = "gallery_1",
            type = MediaType.PHOTO,
            filePath = "/storage/photo1.jpg",
            capturedAt = System.currentTimeMillis() - 86400000 // 1 day ago
        ),
        GalleryItem(
            id = "gallery_2",
            type = MediaType.PHOTO,
            filePath = "/storage/photo2.jpg",
            capturedAt = System.currentTimeMillis() - 172800000 // 2 days ago
        ),
        GalleryItem(
            id = "gallery_3",
            type = MediaType.VIDEO,
            filePath = "/storage/video1.mp4",
            capturedAt = System.currentTimeMillis() - 259200000, // 3 days ago
            duration = 15000 // 15 seconds
        )
    )
    
    val sampleDialogueOptions = listOf(
        DialogueOption(
            id = "opt_1",
            text = "Hello! What's your name?",
            responseText = "Hi there! I'm Cuppa Joe, your friendly neighborhood coffee mug!"
        ),
        DialogueOption(
            id = "opt_2",
            text = "How are you feeling today?",
            responseText = "I'm feeling all warm and cozy! Ready to help you start your day!"
        ),
        DialogueOption(
            id = "opt_3",
            text = "Tell me something interesting!",
            responseText = "Did you know that the first webcam was invented to watch a coffee pot? We mugs are famous!"
        ),
        DialogueOption(
            id = "opt_4",
            text = "Goodbye for now!",
            responseText = "See you later! Stay caffeinated!"
        )
    )
    
    val defaultSettings = AppSettings()
    
    val sampleStreak = Streak(
        currentStreak = 5,
        longestStreak = 12,
        lastActiveDate = System.currentTimeMillis()
    )
}
