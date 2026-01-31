package com.example.scary_eye.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.model.EyeStyle
import com.example.scary_eye.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Animated eye overlay component for detected objects
 */
@Composable
fun EyeOverlay(
    modifier: Modifier = Modifier,
    eyeStyle: EyeStyle = EyeStyle.CUTE,
    showLabel: Boolean = false,
    label: String = "",
    onClick: () -> Unit = {}
) {
    // Blinking animation state
    var isBlinking by remember { mutableStateOf(false) }
    
    // Eye look direction (for idle animation)
    val lookDirection by rememberInfiniteTransition(label = "lookAround").animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "eyeLookDirection"
    )
    
    // Blink timer
    LaunchedEffect(Unit) {
        while (true) {
            delay((3000..5000).random().toLong())
            isBlinking = true
            delay(150)
            isBlinking = false
        }
    }
    
    val eyeColor = when (eyeStyle) {
        EyeStyle.CUTE -> EyeCute
        EyeStyle.SCARY -> EyeScary
        EyeStyle.CARTOON -> EyeCartoon
        EyeStyle.REALISTIC -> EyeRealistic
    }
    
    Column(
        modifier = modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Canvas(
            modifier = Modifier
                .width(80.dp)
                .height(40.dp)
        ) {
            val eyeWidth = size.width / 2 - 8.dp.toPx()
            val eyeHeight = if (isBlinking) 4.dp.toPx() else size.height * 0.8f
            val eyeY = size.height / 2
            
            // Left eye
            drawEye(
                center = Offset(size.width / 4, eyeY),
                width = eyeWidth,
                height = eyeHeight,
                lookOffset = lookDirection * 5,
                eyeColor = eyeColor,
                eyeStyle = eyeStyle,
                isBlinking = isBlinking
            )
            
            // Right eye
            drawEye(
                center = Offset(size.width * 3 / 4, eyeY),
                width = eyeWidth,
                height = eyeHeight,
                lookOffset = lookDirection * 5,
                eyeColor = eyeColor,
                eyeStyle = eyeStyle,
                isBlinking = isBlinking
            )
        }
        
        if (showLabel && label.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = OnSurface
            )
        }
    }
}

private fun DrawScope.drawEye(
    center: Offset,
    width: Float,
    height: Float,
    lookOffset: Float,
    eyeColor: Color,
    eyeStyle: EyeStyle,
    isBlinking: Boolean
) {
    // Eye white (sclera)
    drawOval(
        color = Color.White,
        topLeft = Offset(center.x - width / 2, center.y - height / 2),
        size = Size(width, height)
    )
    
    if (!isBlinking) {
        // Iris
        val irisSize = height * 0.6f
        val irisOffset = Offset(center.x + lookOffset, center.y)
        
        drawCircle(
            color = eyeColor,
            radius = irisSize / 2,
            center = irisOffset
        )
        
        // Pupil
        val pupilSize = irisSize * 0.5f
        drawCircle(
            color = Color.Black,
            radius = pupilSize / 2,
            center = irisOffset
        )
        
        // Highlight (for cute/cartoon style)
        if (eyeStyle == EyeStyle.CUTE || eyeStyle == EyeStyle.CARTOON) {
            drawCircle(
                color = Color.White.copy(alpha = 0.8f),
                radius = pupilSize * 0.3f,
                center = Offset(irisOffset.x - pupilSize / 4, irisOffset.y - pupilSize / 4)
            )
        }
    }
    
    // Eye outline
    drawOval(
        color = Color.Black,
        topLeft = Offset(center.x - width / 2, center.y - height / 2),
        size = Size(width, height),
        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
    )
}

/**
 * Simplified eye emoji overlay for quick display
 */
@Composable
fun EyeEmojiOverlay(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Text(
        text = "👁️ 👁️",
        style = MaterialTheme.typography.headlineLarge,
        modifier = modifier.clickable(onClick = onClick)
    )
}
