package com.example.rickandmortyapi.presentation.viewmodel.state

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Error(val message: String) : DetailUiState()
    object Empty : DetailUiState()
    object Success : DetailUiState()
}