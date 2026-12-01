package com.example.playlistmaker.search.domain.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "track_table")
class Track(@PrimaryKey val trackId : String, val trackName: String, val artistName: String?, var trackTime: String, val artworkUrl100: String, val collectionName: String?, val releaseDate: String?, val primaryGenreName: String, val country: String, val previewUrl: String) { }