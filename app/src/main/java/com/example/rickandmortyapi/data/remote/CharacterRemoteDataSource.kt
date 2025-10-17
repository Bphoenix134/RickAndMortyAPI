package com.example.rickandmortyapi.data.remote

import com.example.rickandmortyapi.data.remote.dto.CharacterDto
import javax.inject.Inject

class CharacterRemoteDataSource @Inject constructor(
    private val api: RickAndMortyApi
) {
    suspend fun getCharacter(
        page: Int?,
        name: String?,
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ): List<CharacterDto> {
        return api.getCharacters(page, name, status, species, type, gender).results
    }

    suspend fun getCharacterById(id: Int): CharacterDto {
        return api.getCharacterById(id)
    }
}