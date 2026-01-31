package com.example.scary_eye.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.model.DialogueOption
import com.example.scary_eye.ui.theme.*

/**
 * Single dialogue option button
 */
@Composable
fun DialogueOptionButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    enabled: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = if (enabled) Primary else SurfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .background(if (enabled) Primary.copy(alpha = 0.1f) else SurfaceVariant.copy(alpha = 0.3f))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (enabled) OnSurface else OnSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Icon(
            imageVector = Icons.AutoMirrored.Filled.Send,
            contentDescription = "Send",
            tint = if (enabled) Primary else OnSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
    }
}

/**
 * List of dialogue options
 */
@Composable
fun DialogueOptionsList(
    options: List<DialogueOption>,
    modifier: Modifier = Modifier,
    onOptionSelected: (DialogueOption) -> Unit = {},
    enabled: Boolean = true
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { option ->
            DialogueOptionButton(
                text = option.text,
                onClick = { onOptionSelected(option) },
                enabled = enabled
            )
        }
    }
}

/**
 * Dialogue input area with options and voice
 */
@Composable
fun DialogueInputArea(
    options: List<DialogueOption>,
    modifier: Modifier = Modifier,
    onOptionSelected: (DialogueOption) -> Unit = {},
    onVoiceInput: () -> Unit = {},
    isProcessing: Boolean = false,
    voiceEnabled: Boolean = true
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Surface)
            .padding(16.dp)
    ) {
        if (isProcessing) {
            // Show loading while processing
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LoadingIndicator()
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Thinking...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariant
                )
            }
        } else {
            // Show dialogue options
            Text(
                text = "Choose a response:",
                style = MaterialTheme.typography.labelMedium,
                color = OnSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            DialogueOptionsList(
                options = options,
                onOptionSelected = onOptionSelected,
                enabled = !isProcessing
            )
            
            if (voiceEnabled) {
                Spacer(modifier = Modifier.height(16.dp))
                
                HorizontalDivider(color = SurfaceVariant)
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Voice input option
                VoiceInputButton(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    onStartRecording = onVoiceInput,
                    onStopRecording = {}
                )
            }
        }
    }
}

@Preview
@Composable
private fun DialogueOptionsPreview() {
    ScaryEyeTheme {
        Column(
            modifier = Modifier
                .background(Background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DialogueOptionButton(text = "Hello! What's your name?")
            DialogueOptionButton(text = "Tell me something interesting!", enabled = false)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            DialogueOptionsList(
                options = listOf(
                    DialogueOption(text = "How are you today?", responseText = ""),
                    DialogueOption(text = "What do you like to do?", responseText = ""),
                    DialogueOption(text = "Goodbye!", responseText = "")
                )
            )
        }
    }
}
