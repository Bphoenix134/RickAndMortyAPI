package com.example.rickandmortyapi.data.mapper

import com.example.rickandmortyapi.data.local.entity.CharacterEntity
import com.example.rickandmortyapi.data.local.entity.LocationEntity
import com.example.rickandmortyapi.data.local.entity.OriginEntity
import com.example.rickandmortyapi.data.remote.dto.CharacterDto
import com.google.gson.Gson
import com.example.rickandmortyapi.domain.model.Character
import com.example.rickandmortyapi.domain.model.Location
import com.example.rickandmortyapi.domain.model.Origin

fun CharacterDto.toEntity(): CharacterEntity {
    return CharacterEntity(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        origin = OriginEntity(origin.name, origin.url),
        location = LocationEntity(location.name, location.url),
        image = image,
        episode = Gson().toJson(episode),
        url = url,
        created = created
    )
}

fun CharacterEntity.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        image = image,
        type = type,
        origin = Origin(origin.name, origin.url),
        location = Location(location.name, location.url),
        episode = Gson().fromJson(episode, Array<String>::class.java).toList(),
        url = url,
        created = created
    )
}

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        gender = gender,
        image = image,
        type = type,
        origin = Origin(origin.name, origin.url),
        location = Location(location.name, location.url),
        episode = episode,
        url = url,
        created = created
    )
}