package com.example.scary_eye.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.*
import com.example.scary_eye.ui.components.*
import com.example.scary_eye.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Character dialog screen for conversations
 */
@Composable
fun CharacterDialogScreen(
    characterId: String,
    onDismiss: () -> Unit = {},
    onSaveToFavorites: () -> Unit = {}
) {
    // Get character from mock data (in production, from ViewModel)
    val character = remember {
        MockDataProvider.sampleCharacters.find { it.id == characterId }
            ?: MockDataProvider.sampleCharacters.first()
    }
    
    var messages by remember { mutableStateOf(listOf<DialogueMessage>()) }
    var isTyping by remember { mutableStateOf(false) }
    var isSaved by remember { mutableStateOf(character.isFavorite) }
    var isVoiceEnabled by remember { mutableStateOf(true) }
    var showCharacterInfo by remember { mutableStateOf(false) }
    
    val dialogueOptions = remember { MockDataProvider.sampleDialogueOptions }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    
    // Initial greeting
    LaunchedEffect(Unit) {
        delay(500)
        isTyping = true
        delay(1500)
        isTyping = false
        messages = messages + DialogueMessage(
            text = "Hi there! I'm ${character.name}, nice to meet you! What would you like to talk about?",
            isFromCharacter = true
        )
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background.copy(alpha = 0.95f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top bar
            CharacterDialogTopBar(
                character = character,
                onDismiss = onDismiss,
                onInfoClick = { showCharacterInfo = !showCharacterInfo }
            )
            
            // Character info panel (expandable)
            AnimatedVisibility(
                visible = showCharacterInfo,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                CharacterInfoPanel(character = character)
            }
            
            // Messages list
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(messages) { message ->
                    if (message.isFromCharacter) {
                        CharacterSpeechBubble(
                            text = message.text,
                            characterEmoji = character.avatarEmoji,
                            characterName = character.name
                        )
                    } else {
                        SpeechBubble(
                            text = message.text,
                            isFromCharacter = false
                        )
                    }
                }
                
                // Typing indicator
                if (isTyping) {
                    item {
                        CharacterSpeechBubble(
                            text = "",
                            characterEmoji = character.avatarEmoji,
                            characterName = character.name,
                            showTypingIndicator = true
                        )
                    }
                }
            }
            
            // Dialogue options
            DialogueInputArea(
                options = dialogueOptions,
                onOptionSelected = { option ->
                    // Add user message
                    messages = messages + DialogueMessage(
                        text = option.text,
                        isFromCharacter = false
                    )
                    
                    // Scroll to bottom
                    scope.launch {
                        delay(100)
                        listState.animateScrollToItem(messages.size - 1)
                    }
                    
                    // Simulate character response
                    scope.launch {
                        delay(500)
                        isTyping = true
                        delay(1500)
                        isTyping = false
                        messages = messages + DialogueMessage(
                            text = option.responseText,
                            isFromCharacter = true
                        )
                        delay(100)
                        listState.animateScrollToItem(messages.size - 1)
                    }
                },
                isProcessing = isTyping,
                voiceEnabled = isVoiceEnabled
            )
            
            // Bottom action bar
            DialogBottomActionBar(
                onSaveClick = {
                    isSaved = !isSaved
                    onSaveToFavorites()
                },
                onVoiceToggle = { isVoiceEnabled = !isVoiceEnabled },
                isSaved = isSaved,
                isVoiceEnabled = isVoiceEnabled
            )
        }
    }
}

/**
 * Top bar for character dialog
 */
@Composable
private fun CharacterDialogTopBar(
    character: Character,
    onDismiss: () -> Unit,
    onInfoClick: () -> Unit
) {
    Surface(
        color = Surface,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Close button
            IconButton(onClick = onDismiss) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = OnSurface
                )
            }
            
            // Character avatar and name
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SurfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = character.avatarEmoji,
                        fontSize = 20.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = character.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = OnSurface
                    )
                    Text(
                        text = character.objectType,
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant
                    )
                }
            }
            
            // Info button
            IconButton(onClick = onInfoClick) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Character info",
                    tint = OnSurfaceVariant
                )
            }
        }
    }
}

/**
 * Expandable character info panel
 */
@Composable
private fun CharacterInfoPanel(
    character: Character
) {
    Surface(
        color = SurfaceVariant,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            InfoRow(label = "Personality", value = character.personality)
            InfoRow(label = "Object", value = character.objectType)
            InfoRow(label = "Mood", value = character.mood.name.lowercase().replaceFirstChar { it.uppercase() })
            InfoRow(label = "Created", value = "Just now")
        }
    }
}

/**
 * Info row for character details
 */
@Composable
private fun InfoRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurfaceVariant,
            modifier = Modifier.width(100.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurface
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CharacterDialogScreenPreview() {
    ScaryEyeTheme {
        CharacterDialogScreen(characterId = "char_1")
    }
}
