package com.example.playlistmaker.main.data.impl

import androidx.room.Entity
import androidx.room.ForeignKey
import org.koin.core.time.TimeInMillis

@Entity(
    tableName = "playlist_tracks_table",
    primaryKeys = ["playlistId", "trackId"],
    foreignKeys = [
        ForeignKey(
            entity = PlaylistsEntity::class,
            parentColumns = ["playlistId"],
            childColumns = ["playlistId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PlaylistTrackEntity(
    val playlistId: Int,
    val trackId: String,
    val trackName: String,
    val artistName: String?,
    val trackTime: String,
    val artworkUrl100: String,
    val collectionName: String?,
    val releaseDate: String?,
    val primaryGenreName: String?,
    val country: String?,
    val previewUrl: String?,
    val addedAt: Long = System.currentTimeMillis()
)
