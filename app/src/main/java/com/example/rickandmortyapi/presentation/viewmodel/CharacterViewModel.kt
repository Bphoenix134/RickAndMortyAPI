package com.example.rickandmortyapi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.CombinedLoadStates
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.rickandmortyapi.domain.model.Character
import com.example.rickandmortyapi.domain.repository.CharacterRepository
import com.example.rickandmortyapi.domain.usecase.GetCharacterByIdUseCase
import com.example.rickandmortyapi.domain.usecase.GetCharactersUseCase
import com.example.rickandmortyapi.presentation.viewmodel.state.CharacterUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val getCharacterByIdUseCase: GetCharacterByIdUseCase,
    private val repository: CharacterRepository
): ViewModel() {
    private val _searchQuery = MutableStateFlow<String?>(null)
    val searchQuery: StateFlow<String?> = _searchQuery.asStateFlow()

    private val _statusFilter = MutableStateFlow<String?>(null)
    val statusFilter: StateFlow<String?> = _statusFilter.asStateFlow()

    private val _speciesFilter = MutableStateFlow<String?>(null)
    val speciesFilter: StateFlow<String?> = _speciesFilter.asStateFlow()

    private val _typeFilter = MutableStateFlow<String?>(null)
    val typeFilter: StateFlow<String?> = _typeFilter.asStateFlow()

    private val _genderFilter = MutableStateFlow<String?>(null)
    val genderFilter: StateFlow<String?> = _genderFilter.asStateFlow()

    private val _charactersFlow = MutableStateFlow<Flow<PagingData<Character>>?>(null)
    val charactersFlow: StateFlow<Flow<PagingData<Character>>?> = _charactersFlow.asStateFlow()

    private val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Idle)
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    @OptIn(FlowPreview::class)
    private fun loadCharacters() {
        _uiState.value = CharacterUiState.Loading
        viewModelScope.launch {
            try {
                val flow = getCharactersUseCase(
                    name = searchQuery.value,
                    status = statusFilter.value,
                    species = speciesFilter.value,
                    type = typeFilter.value,
                    gender = genderFilter.value
                ).cachedIn(viewModelScope)

                _charactersFlow.value = flow

            } catch (e: Exception) {
                _uiState.value = CharacterUiState.Error(e.message ?: "Ошибка загрузки данных")
            }
        }
    }

    fun updateSearchQuery(query: String?) {
        _searchQuery.value = query
        _uiState.value = CharacterUiState.Loading
        loadCharacters()
    }

    fun updateFilters(
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ) {
        _statusFilter.value = status
        _speciesFilter.value = species
        _typeFilter.value = type
        _genderFilter.value = gender
        _uiState.value = CharacterUiState.Loading
        loadCharacters()
    }

    fun refresh() {
        _uiState.value = CharacterUiState.Loading
        loadCharacters()
    }

    fun handleLoadStates(loadStates: CombinedLoadStates) {
        when {
            loadStates.refresh is LoadState.Loading || loadStates.append is LoadState.Loading -> {
                _uiState.value = CharacterUiState.Loading
            }
            loadStates.refresh is LoadState.Error -> {
                val error = (loadStates.refresh as LoadState.Error).error
                _uiState.value = CharacterUiState.Error(error.message ?: "Ошибка загрузки")
            }
            loadStates.append is LoadState.Error -> {
                val error = (loadStates.append as LoadState.Error).error
                _uiState.value = CharacterUiState.Error(error.message ?: "Ошибка подгрузки")
            }
            loadStates.refresh is LoadState.NotLoading && loadStates.append.endOfPaginationReached -> {
                _uiState.value = CharacterUiState.Success
            }
            else -> {
                _uiState.value = CharacterUiState.Idle
            }
        }
    }
}