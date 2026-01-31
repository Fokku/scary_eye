package com.example.scary_eye.data.model

import java.util.UUID

/**
 * Represents an object detected by the camera/ML model
 */
data class DetectedObject(
    val id: String = UUID.randomUUID().toString(),
    val label: String,
    val confidence: Float,
    val boundingBox: BoundingBox,
    val hasEyes: Boolean = true, // Whether eyes have been placed on this object
    val eyeStyle: EyeStyle = EyeStyle.CUTE
)

/**
 * Bounding box coordinates for detected objects
 * All values are normalized (0.0 to 1.0)
 */
data class BoundingBox(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float
) {
    val centerX: Float get() = (left + right) / 2
    val centerY: Float get() = (top + bottom) / 2
    val width: Float get() = right - left
    val height: Float get() = bottom - top
}

/**
 * Available eye styles for AR overlays
 */
enum class EyeStyle {
    CUTE,
    SCARY,
    CARTOON,
    REALISTIC
}
