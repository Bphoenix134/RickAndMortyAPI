package com.example.rickandmortyapi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.rickandmortyapi.data.local.entity.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1, exportSchema = true)
abstract class AppDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
}