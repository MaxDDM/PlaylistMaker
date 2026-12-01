package com.example.playlistmaker.main.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

@Dao
interface TracksDAO {
    @Insert(entity = Track::class, onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewTrack(track: Track)

    @Query("SELECT * FROM track_table")
    fun getTracks(): Flow<List<Track>>

    @Delete(entity = Track::class)
    suspend fun deleteTrack(track: Track)

    @Query("SELECT * FROM track_table WHERE trackId = :id")
    suspend fun getTrackById(id: String): Track?
}