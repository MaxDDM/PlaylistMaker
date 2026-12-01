package com.example.playlistmaker.main.data

import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface TracksClient {
    suspend fun storeTrack(data: Track)
    fun getTracks(): Flow<List<Track>>
    suspend fun deleteTrack(track: Track)
    suspend fun getTrackById(id: String): Track?
}