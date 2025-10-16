package com.example.rickandmortyapi.data.remote.dto

data class CharactersResponse(
    val info: InfoDto,
    val results: List<CharacterDto>
)
