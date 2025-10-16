package com.example.rickandmortyapi.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromEpisodeList(episode: List<String>?): String? {
        return gson.toJson(episode)
    }

    @TypeConverter
    fun toEpisodeList(episodeList: String?): List<String>? {
        if (episodeList == null) return null
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(episodeList, listType)
    }
}