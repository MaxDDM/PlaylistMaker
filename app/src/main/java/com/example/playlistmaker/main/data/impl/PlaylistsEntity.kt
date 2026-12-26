package com.example.playlistmaker.main.data.impl

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "playlist_tracks_entity")
data class PlaylistsEntity(@PrimaryKey(autoGenerate = true) val playlistId: Int = 0, val name: String, val tracks: List<TrackEntity>)