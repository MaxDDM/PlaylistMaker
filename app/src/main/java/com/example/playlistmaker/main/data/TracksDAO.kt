package com.example.playlistmaker.main.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

@Dao
interface TracksDAO {
    @Insert(entity = TrackEntity::class, onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewTrack(track: TrackEntity)

    @Query("SELECT * FROM track_table ORDER BY rowid DESC")
    fun getTracks(): Flow<List<TrackEntity>>

    @Delete(entity = TrackEntity::class)
    suspend fun deleteTrack(track: TrackEntity)

    @Query("SELECT * FROM track_table WHERE trackId = :id")
    suspend fun getTrackById(id: String): TrackEntity?
}