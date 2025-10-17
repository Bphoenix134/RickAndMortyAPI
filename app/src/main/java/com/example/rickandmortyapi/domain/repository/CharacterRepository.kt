package com.example.rickandmortyapi.domain.repository

import androidx.paging.PagingData
import com.example.rickandmortyapi.domain.model.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharacters(
        name: String? = null,
        status: String? = null,
        species: String? = null,
        type: String? = null,
        gender: String? = null
    ) : Flow<PagingData<Character>>

    suspend fun getCharacterById(id: Int): Character?
}