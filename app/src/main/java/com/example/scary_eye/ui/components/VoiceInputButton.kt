package com.example.scary_eye.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.ui.theme.*

/**
 * Voice input states
 */
enum class VoiceInputState {
    IDLE,
    RECORDING,
    PROCESSING,
    ERROR
}

/**
 * Hold-to-talk voice input button
 */
@Composable
fun VoiceInputButton(
    modifier: Modifier = Modifier,
    state: VoiceInputState = VoiceInputState.IDLE,
    enabled: Boolean = true,
    onStartRecording: () -> Unit = {},
    onStopRecording: () -> Unit = {}
) {
    // Pulse animation for recording state
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )
    
    val backgroundColor = when (state) {
        VoiceInputState.IDLE -> SurfaceVariant
        VoiceInputState.RECORDING -> Secondary
        VoiceInputState.PROCESSING -> Primary
        VoiceInputState.ERROR -> Error
    }
    
    val iconColor = when (state) {
        VoiceInputState.IDLE -> OnSurface
        else -> OnPrimary
    }
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            // Pulse ring for recording
            if (state == VoiceInputState.RECORDING) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .scale(pulseScale)
                        .clip(CircleShape)
                        .background(Secondary.copy(alpha = 0.3f))
                )
            }
            
            // Main button
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(if (enabled) backgroundColor else SurfaceVariant.copy(alpha = 0.5f))
                    .pointerInput(enabled) {
                        if (enabled) {
                            detectTapGestures(
                                onPress = {
                                    onStartRecording()
                                    tryAwaitRelease()
                                    onStopRecording()
                                }
                            )
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    VoiceInputState.PROCESSING -> {
                        LoadingIndicator(dotColor = iconColor)
                    }
                    else -> {
                        Icon(
                            imageVector = if (enabled) Icons.Default.Mic else Icons.Default.MicOff,
                            contentDescription = when (state) {
                                VoiceInputState.IDLE -> "Hold to speak"
                                VoiceInputState.RECORDING -> "Recording..."
                                VoiceInputState.PROCESSING -> "Processing..."
                                VoiceInputState.ERROR -> "Error"
                            },
                            tint = iconColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = when (state) {
                VoiceInputState.IDLE -> "Hold to speak"
                VoiceInputState.RECORDING -> "Listening..."
                VoiceInputState.PROCESSING -> "Processing..."
                VoiceInputState.ERROR -> "Try again"
            },
            style = MaterialTheme.typography.labelSmall,
            color = OnSurfaceVariant
        )
    }
}

/**
 * Simple voice toggle button
 */
@Composable
fun VoiceToggleButton(
    isEnabled: Boolean,
    modifier: Modifier = Modifier,
    onToggle: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(if (isEnabled) Primary else SurfaceVariant)
            .pointerInput(Unit) {
                detectTapGestures(onTap = { onToggle() })
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isEnabled) Icons.Default.Mic else Icons.Default.MicOff,
            contentDescription = if (isEnabled) "Voice enabled" else "Voice disabled",
            tint = if (isEnabled) OnPrimary else OnSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview
@Composable
private fun VoiceInputButtonPreview() {
    ScaryEyeTheme {
        Row(
            modifier = Modifier
                .background(Background)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            VoiceInputButton(state = VoiceInputState.IDLE)
            VoiceInputButton(state = VoiceInputState.RECORDING)
            VoiceInputButton(state = VoiceInputState.PROCESSING)
        }
    }
}
