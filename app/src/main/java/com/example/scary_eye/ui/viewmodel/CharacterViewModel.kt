package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.Character
import com.example.scary_eye.data.model.DialogueMessage
import com.example.scary_eye.data.model.DialogueOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * UI state for character dialog screen
 */
data class CharacterDialogUiState(
    val character: Character? = null,
    val messages: List<DialogueMessage> = emptyList(),
    val dialogueOptions: List<DialogueOption> = emptyList(),
    val isTyping: Boolean = false,
    val isSaved: Boolean = false,
    val isVoiceEnabled: Boolean = true,
    val showCharacterInfo: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for character dialog screen
 */
class CharacterViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(CharacterDialogUiState())
    val uiState: StateFlow<CharacterDialogUiState> = _uiState.asStateFlow()
    
    fun loadCharacter(characterId: String) {
        val character = MockDataProvider.sampleCharacters.find { it.id == characterId }
            ?: MockDataProvider.sampleCharacters.first()
        
        _uiState.value = _uiState.value.copy(
            character = character,
            dialogueOptions = MockDataProvider.sampleDialogueOptions,
            isSaved = character.isFavorite
        )
    }
    
    fun sendMessage(option: DialogueOption) {
        // Add user message
        val userMessage = DialogueMessage(
            text = option.text,
            isFromCharacter = false
        )
        
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + userMessage,
            isTyping = true
        )
        
        // Simulate character response (in production, call Gemini API)
        // For mock, we just add the response after a delay
        val characterResponse = DialogueMessage(
            text = option.responseText,
            isFromCharacter = true
        )
        
        // Note: In production, this would be handled with coroutines and API call
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + characterResponse,
            isTyping = false
        )
    }
    
    fun setTyping(isTyping: Boolean) {
        _uiState.value = _uiState.value.copy(isTyping = isTyping)
    }
    
    fun addCharacterMessage(text: String) {
        val message = DialogueMessage(
            text = text,
            isFromCharacter = true
        )
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + message
        )
    }
    
    fun toggleSaved() {
        _uiState.value = _uiState.value.copy(
            isSaved = !_uiState.value.isSaved
        )
    }
    
    fun toggleVoice() {
        _uiState.value = _uiState.value.copy(
            isVoiceEnabled = !_uiState.value.isVoiceEnabled
        )
    }
    
    fun toggleCharacterInfo() {
        _uiState.value = _uiState.value.copy(
            showCharacterInfo = !_uiState.value.showCharacterInfo
        )
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
