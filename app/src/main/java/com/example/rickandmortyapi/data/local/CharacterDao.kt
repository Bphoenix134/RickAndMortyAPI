package com.example.rickandmortyapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.rickandmortyapi.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacters(characters: List<CharacterEntity>)

    @Query("SELECT * FROM characters ORDER BY id ASC LIMIT :limit OFFSET :offset")
    fun getPagedCharacters(offset: Int, limit: Int): Flow<List<CharacterEntity>>

    @Query("""
        SELECT * FROM characters
        WHERE (:name IS NULL OR name LIKE '%' || :name || '%')
        AND (:status IS NULL OR status = :status)
        AND (:species IS NULL OR species = :species)
        AND (:type IS NULL OR type = :type)
        AND (:gender IS NULL OR gender = :gender)
        ORDER BY id ASC
    """)
    fun getFilteredCharacters(
        name: String?,
        status: String?,
        species: String?,
        type: String?,
        gender: String?
    ) : Flow<List<CharacterEntity>>

    @Query("SELECT * FROM characters WHERE id = :id")
    suspend fun getCharactersById(id: Int): CharacterEntity?

   @Query("DELETE FROM characters")
   suspend fun clearCharacters()
}