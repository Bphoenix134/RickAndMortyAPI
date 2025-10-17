package com.example.rickandmortyapi.domain.model

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String,
    val type: String? = null,
    val origin: Origin? = null,
    val location: Location? = null,
    val episode: List<String> = emptyList(),
    val url: String? = null,
    val created: String? = null
)
