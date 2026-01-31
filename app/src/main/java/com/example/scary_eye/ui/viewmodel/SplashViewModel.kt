package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for splash screen
 */
class SplashViewModel : ViewModel() {
    
    private val _hasCompletedOnboarding = MutableStateFlow(false)
    val hasCompletedOnboarding: StateFlow<Boolean> = _hasCompletedOnboarding.asStateFlow()
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        checkOnboardingStatus()
    }
    
    private fun checkOnboardingStatus() {
        // In production, check SharedPreferences or DataStore
        // For now, always show onboarding
        _hasCompletedOnboarding.value = false
        _isLoading.value = false
    }
    
    fun setOnboardingCompleted() {
        _hasCompletedOnboarding.value = true
        // In production, persist this to SharedPreferences or DataStore
    }
}
