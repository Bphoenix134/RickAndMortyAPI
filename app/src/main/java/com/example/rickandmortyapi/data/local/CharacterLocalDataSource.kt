package com.example.rickandmortyapi.data.local

import com.example.rickandmortyapi.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharacterLocalDataSource @Inject constructor(
    private val dao: CharacterDao
) {
    suspend fun insertAll(characters: List<CharacterEntity>) {
        dao.insertCharacters(characters)
    }

    fun getCharactersPaging(
        name: String?,
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ): Flow<List<CharacterEntity>> {
        return dao.getFilteredCharacters(name, status, species, type,gender)
    }

    suspend fun getCharacterById(id: Int): CharacterEntity? {
        return dao.getCharactersById(id)
    }

    suspend fun clearAll() {
        dao.clearCharacters()
    }
}