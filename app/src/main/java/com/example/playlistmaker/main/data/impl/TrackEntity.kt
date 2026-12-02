package com.example.playlistmaker.main.data.impl

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "track_table")
class TrackEntity(@PrimaryKey val trackId : String, val trackName: String, val artistName: String?, var trackTime: String, val artworkUrl100: String, val collectionName: String?, val releaseDate: String?, val primaryGenreName: String, val country: String, val previewUrl: String) { }