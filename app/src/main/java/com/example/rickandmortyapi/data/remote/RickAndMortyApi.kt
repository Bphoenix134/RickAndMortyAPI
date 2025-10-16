package com.example.rickandmortyapi.data.remote

import com.example.rickandmortyapi.data.remote.dto.CharacterDto
import com.example.rickandmortyapi.data.remote.dto.CharactersResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getListOfCharacters(
        @Query("page") page: Int? = null,
        @Query("name") name: String? = null,
        @Query("status") status: String? = null,
        @Query("species") species: String? = null,
        @Query("type") type: String? = null,
        @Query("gender") gender: String? = null
    ): CharactersResponse

    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ) : CharacterDto
}
