package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for onboarding screen
 */
class OnboardingViewModel : ViewModel() {
    
    private val _currentPage = MutableStateFlow(0)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()
    
    val totalPages = 3
    
    fun nextPage() {
        if (_currentPage.value < totalPages - 1) {
            _currentPage.value++
        }
    }
    
    fun previousPage() {
        if (_currentPage.value > 0) {
            _currentPage.value--
        }
    }
    
    fun setPage(page: Int) {
        if (page in 0 until totalPages) {
            _currentPage.value = page
        }
    }
    
    fun isLastPage(): Boolean = _currentPage.value == totalPages - 1
}
