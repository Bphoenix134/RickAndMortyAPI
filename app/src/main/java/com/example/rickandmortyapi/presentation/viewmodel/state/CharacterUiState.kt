package com.example.rickandmortyapi.presentation.viewmodel.state

sealed class CharacterUiState {
    object Idle : CharacterUiState()
    object Loading : CharacterUiState()
    data class Error(val message: String) : CharacterUiState()
    object Empty : CharacterUiState()
    object Success : CharacterUiState()
}