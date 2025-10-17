package com.example.rickandmortyapi.data.local

import androidx.paging.PagingSource
import com.example.rickandmortyapi.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharacterLocalDataSource @Inject constructor(
    private val dao: CharacterDao
) {
    suspend fun insertAll(characters: List<CharacterEntity>) {
        dao.insertAll(characters)
    }

    fun getCharactersPaging(
        name: String?,
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ): PagingSource<Int, CharacterEntity> {
        return dao.getCharactersPaging(name, status, species, type, gender)
    }

    suspend fun getCharacterById(id: Int): CharacterEntity? {
        return dao.getCharactersById(id)
    }

    suspend fun clearAll() {
        dao.clearAll()
    }
}