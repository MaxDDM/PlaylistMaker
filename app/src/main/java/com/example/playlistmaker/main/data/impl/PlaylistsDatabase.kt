package com.example.playlistmaker.main.data.impl

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.playlistmaker.main.data.PlaylistsDAO

@Database(
    entities = [PlaylistsEntity::class, PlaylistTrackEntity::class],
    version = 5,
    exportSchema = false
)
abstract class PlaylistsDatabase : RoomDatabase() {
    abstract fun getPlaylistsTracksDao(): PlaylistsDAO
}