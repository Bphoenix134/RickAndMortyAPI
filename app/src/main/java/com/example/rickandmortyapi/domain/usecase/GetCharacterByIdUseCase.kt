package com.example.rickandmortyapi.domain.usecase

import com.example.rickandmortyapi.domain.model.Character
import com.example.rickandmortyapi.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharacterByIdUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int): Character? {
        return repository.getCharacterById(id)
    }
}