package com.example.rickandmortyapi.data.local

import androidx.room.Database
import androidx.room.TypeConverters
import com.example.rickandmortyapi.data.local.entity.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDatabase {
    abstract fun characterDao(): CharacterDao
}