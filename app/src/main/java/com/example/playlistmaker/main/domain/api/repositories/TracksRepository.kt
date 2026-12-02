package com.example.playlistmaker.main.domain.api.repositories

import androidx.room.Query
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface TracksRepository {
    suspend fun insertNewTrack(track: Track)
    fun getTracks(): Flow<List<Track?>>
    suspend fun deleteTrack(track: Track)
    suspend fun getTrackById(id: String): Track?
}