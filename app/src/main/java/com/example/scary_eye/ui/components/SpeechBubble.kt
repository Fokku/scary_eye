package com.example.scary_eye.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.ui.theme.*

/**
 * Speech bubble component for dialogue display
 */
@Composable
fun SpeechBubble(
    text: String,
    modifier: Modifier = Modifier,
    isFromCharacter: Boolean = true,
    showTypingIndicator: Boolean = false
) {
    val bubbleShape = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = if (isFromCharacter) 4.dp else 16.dp,
        bottomEnd = if (isFromCharacter) 16.dp else 4.dp
    )
    
    val backgroundColor = if (isFromCharacter) Surface else Primary
    val textColor = if (isFromCharacter) OnSurface else OnPrimary
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = if (isFromCharacter) 0.dp else 48.dp,
                end = if (isFromCharacter) 48.dp else 0.dp
            )
    ) {
        Column(
            modifier = Modifier
                .clip(bubbleShape)
                .background(backgroundColor)
                .padding(12.dp)
                .align(if (isFromCharacter) Alignment.CenterStart else Alignment.CenterEnd)
        ) {
            if (showTypingIndicator) {
                TypingIndicator()
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = textColor
                )
            }
        }
    }
}

/**
 * Animated typing indicator (three bouncing dots)
 */
@Composable
fun TypingIndicator(
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "typing")
    
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            val delay = index * 150
            val offsetY by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = -8f,
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = 400,
                        delayMillis = delay,
                        easing = EaseInOutSine
                    ),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "dot$index"
            )
            
            Box(
                modifier = Modifier
                    .offset(y = offsetY.dp)
                    .size(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(OnSurfaceVariant)
            )
        }
    }
}

/**
 * Character speech bubble with avatar
 */
@Composable
fun CharacterSpeechBubble(
    text: String,
    characterEmoji: String,
    characterName: String,
    modifier: Modifier = Modifier,
    showTypingIndicator: Boolean = false
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        // Avatar
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(SurfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = characterEmoji,
                style = MaterialTheme.typography.titleLarge
            )
        }
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Column {
            Text(
                text = characterName,
                style = MaterialTheme.typography.labelMedium,
                color = OnSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp))
                    .background(Surface)
                    .padding(12.dp)
            ) {
                if (showTypingIndicator) {
                    TypingIndicator()
                } else {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyLarge,
                        color = OnSurface
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun SpeechBubblePreview() {
    ScaryEyeTheme {
        Column(
            modifier = Modifier
                .background(Background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SpeechBubble(
                text = "Hello! I'm Cuppa Joe, your friendly coffee mug!",
                isFromCharacter = true
            )
            SpeechBubble(
                text = "Nice to meet you!",
                isFromCharacter = false
            )
            SpeechBubble(
                text = "",
                isFromCharacter = true,
                showTypingIndicator = true
            )
        }
    }
}
