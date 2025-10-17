package com.example.rickandmortyapi.data.local

import androidx.room.Database
import com.example.rickandmortyapi.data.local.entity.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase {
    abstract fun characterDao(): CharacterDao
}