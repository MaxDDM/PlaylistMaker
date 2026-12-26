package com.example.playlistmaker.main.data.impl

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.playlistmaker.main.data.PlaylistsDAO

@Database(
    version = 3,
    entities = [
        PlaylistsEntity::class
    ]
)
@TypeConverters(TrackListConverter::class)
abstract class PlaylistsDatabase : RoomDatabase() {
    abstract fun getPlaylistsTracksDao(): PlaylistsDAO
}