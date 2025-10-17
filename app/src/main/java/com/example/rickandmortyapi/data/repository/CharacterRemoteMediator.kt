package com.example.rickandmortyapi.data.repository

import android.net.http.HttpException
import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.rickandmortyapi.data.local.AppDatabase
import com.example.rickandmortyapi.data.local.entity.CharacterEntity
import com.example.rickandmortyapi.data.mapper.toEntity
import com.example.rickandmortyapi.data.remote.CharacterRemoteDataSource
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class CharacterRemoteMediator(
    private val remoteDataSource: CharacterRemoteDataSource,
    private val database: AppDatabase,
    private val name: String?,
    private val status: String?,
    private val species: String?,
    private val type: String?,
    private val gender: String?
) : RemoteMediator<Int, CharacterEntity>() {

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CharacterEntity>
    ): MediatorResult {
        val page = when (loadType) {
            LoadType.REFRESH -> 1
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull() ?: return MediatorResult.Success(endOfPaginationReached = true)
                (lastItem.id / state.config.pageSize) + 1
            }
        }

        try {
            val characters = remoteDataSource.getCharacter(page, name, status, species, type, gender)
            val endOfPagination = characters.isEmpty()

            database.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    database.characterDao().clearAll()
                }
                val entities = characters.map { it.toEntity() }
                database.characterDao().insertAll(entities)
            }

            return MediatorResult.Success(endOfPaginationReached = endOfPagination)
        } catch (e: IOException) {
            return MediatorResult.Error(e)
        } catch (e: HttpException) {
            return MediatorResult.Error(e)
        }
    }
}