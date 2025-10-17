package com.example.rickandmortyapi.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.rickandmortyapi.data.local.AppDatabase
import com.example.rickandmortyapi.data.local.CharacterLocalDataSource
import com.example.rickandmortyapi.data.mapper.toDomain
import com.example.rickandmortyapi.data.mapper.toEntity
import com.example.rickandmortyapi.data.remote.CharacterRemoteDataSource
import com.example.rickandmortyapi.domain.repository.CharacterRepository
import com.example.rickandmortyapi.domain.model.Character
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val remoteDataSource: CharacterRemoteDataSource,
    private val localDataSource: CharacterLocalDataSource,
    private val database: AppDatabase
) : CharacterRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getCharacters(
        name: String?,
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ): Flow<PagingData<Character>> {
        val pagingSourceFactory = {
            localDataSource.getCharactersPaging(name, status, species, type, gender)
        }

        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, enablePlaceholders = false),
            remoteMediator = CharacterRemoteMediator(
                remoteDataSource = remoteDataSource,
                database = database,
                name = name,
                status = status,
                species = species,
                type = type,
                gender = gender
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }
    }

    override suspend fun getCharacterById(id: Int): Character? {
        return try {
            val remote = remoteDataSource.getCharacterById(id)
            localDataSource.insertAll(listOf(remote.toEntity()))
            remote.toDomain()
        } catch (e: Exception) {
            localDataSource.getCharacterById(id)?.toDomain()
        }
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}