package com.example.scary_eye.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.Character
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * UI state for favorites screen
 */
data class FavoritesUiState(
    val characters: List<Character> = emptyList(),
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for favorites screen
 */
class FavoritesViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()
    
    private val allFavorites: List<Character>
    
    init {
        // Load favorites from mock data
        allFavorites = MockDataProvider.sampleCharacters.filter { it.isFavorite }
        _uiState.value = _uiState.value.copy(characters = allFavorites)
    }
    
    fun setSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        filterCharacters()
    }
    
    fun toggleSearch() {
        _uiState.value = _uiState.value.copy(
            isSearchActive = !_uiState.value.isSearchActive
        )
        if (!_uiState.value.isSearchActive) {
            setSearchQuery("")
        }
    }
    
    private fun filterCharacters() {
        val query = _uiState.value.searchQuery
        val filtered = if (query.isEmpty()) {
            allFavorites
        } else {
            allFavorites.filter { character ->
                character.name.contains(query, ignoreCase = true) ||
                character.objectType.contains(query, ignoreCase = true)
            }
        }
        _uiState.value = _uiState.value.copy(characters = filtered)
    }
    
    fun toggleFavorite(characterId: String) {
        // In production, update the favorite status in repository
        val updatedCharacters = _uiState.value.characters.map { character ->
            if (character.id == characterId) {
                character.copy(isFavorite = !character.isFavorite)
            } else {
                character
            }
        }
        _uiState.value = _uiState.value.copy(characters = updatedCharacters)
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
