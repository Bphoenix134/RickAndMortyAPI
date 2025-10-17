package com.example.rickandmortyapi.di

import com.example.rickandmortyapi.data.local.AppDatabase
import com.example.rickandmortyapi.data.local.CharacterLocalDataSource
import com.example.rickandmortyapi.data.remote.CharacterRemoteDataSource
import com.example.rickandmortyapi.data.repository.CharacterRepositoryImpl
import com.example.rickandmortyapi.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCharacterRepository(
        remote: CharacterRemoteDataSource,
        local: CharacterLocalDataSource,
        database: AppDatabase
    ): CharacterRepository {
        return CharacterRepositoryImpl(remote, local, database)
    }
}