package com.example.scary_eye.data.model

import java.util.UUID

/**
 * Represents a captured photo or video in the gallery
 */
data class GalleryItem(
    val id: String = UUID.randomUUID().toString(),
    val type: MediaType,
    val filePath: String,
    val thumbnailPath: String? = null,
    val capturedAt: Long = System.currentTimeMillis(),
    val characterId: String? = null, // Associated character if any
    val duration: Long? = null // For videos, duration in milliseconds
)

/**
 * Types of media in the gallery
 */
enum class MediaType {
    PHOTO,
    VIDEO
}
