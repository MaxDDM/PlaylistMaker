package com.example.playlistmaker.main.data.impl

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.playlistmaker.main.data.TracksDAO
import com.example.playlistmaker.search.domain.models.Track

@Database(
    version = 1,
    entities = [
        TrackEntity::class
    ]
)
abstract class TrackDatabase : RoomDatabase() {
    abstract fun getTracksDao(): TracksDAO
}