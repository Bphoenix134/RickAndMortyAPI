package com.example.rickandmortyapi.di

import android.content.Context
import androidx.room.Room
import com.example.rickandmortyapi.data.local.AppDatabase
import com.example.rickandmortyapi.data.local.CharacterDao

object DatabaseModule {
    fun provideDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "character_db"
        ).build()
    }

    fun provideCharacterDao(database: AppDatabase): CharacterDao {
        return database.characterDao()
    }
}