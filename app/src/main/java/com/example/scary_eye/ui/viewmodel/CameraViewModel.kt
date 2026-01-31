package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.DetectedObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * UI state for camera screen
 */
data class CameraUiState(
    val isDetecting: Boolean = true,
    val detectedObjects: List<DetectedObject> = emptyList(),
    val selectedObjectId: String? = null,
    val isRecording: Boolean = false,
    val isVoiceEnabled: Boolean = true,
    val error: String? = null
)

/**
 * ViewModel for main camera screen
 */
class CameraViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState: StateFlow<CameraUiState> = _uiState.asStateFlow()
    
    init {
        // Load mock detected objects
        _uiState.value = _uiState.value.copy(
            detectedObjects = MockDataProvider.sampleDetectedObjects
        )
    }
    
    fun selectObject(objectId: String) {
        _uiState.value = _uiState.value.copy(selectedObjectId = objectId)
    }
    
    fun clearSelection() {
        _uiState.value = _uiState.value.copy(selectedObjectId = null)
    }
    
    fun toggleDetection() {
        _uiState.value = _uiState.value.copy(
            isDetecting = !_uiState.value.isDetecting
        )
    }
    
    fun toggleVoice() {
        _uiState.value = _uiState.value.copy(
            isVoiceEnabled = !_uiState.value.isVoiceEnabled
        )
    }
    
    fun startRecording() {
        _uiState.value = _uiState.value.copy(isRecording = true)
    }
    
    fun stopRecording() {
        _uiState.value = _uiState.value.copy(isRecording = false)
    }
    
    fun captureScreenshot() {
        // In production, trigger screenshot capture
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
