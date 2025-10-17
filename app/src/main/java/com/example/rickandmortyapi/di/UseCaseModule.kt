package com.example.rickandmortyapi.di

import com.example.rickandmortyapi.domain.repository.CharacterRepository
import com.example.rickandmortyapi.domain.usecase.GetCharacterByIdUseCase
import com.example.rickandmortyapi.domain.usecase.GetCharactersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetCharactersUseCase(repository: CharacterRepository): GetCharactersUseCase {
        return GetCharactersUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetCharacterByIdUseCase(repository: CharacterRepository): GetCharacterByIdUseCase {
        return GetCharacterByIdUseCase(repository)
    }
}