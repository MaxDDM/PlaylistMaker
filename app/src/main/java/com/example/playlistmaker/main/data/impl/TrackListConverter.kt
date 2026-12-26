package com.example.playlistmaker.main.data.impl

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TrackListConverter {

    private val gson = Gson()

    @TypeConverter
    fun fromTrackList(tracks: List<TrackEntity>?): String {
        return gson.toJson(tracks ?: emptyList<TrackEntity>())
    }

    @TypeConverter
    fun toTrackList(tracksJson: String?): List<TrackEntity> {
        if (tracksJson.isNullOrEmpty()) return emptyList()
        val type = object : TypeToken<List<TrackEntity>>() {}.type
        return gson.fromJson(tracksJson, type)
    }
}