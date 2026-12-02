package com.example.playlistmaker.main.data

import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface TracksClient {
    suspend fun storeTrack(data: TrackEntity)
    fun getTracks(): Flow<List<TrackEntity>>
    suspend fun deleteTrack(track: TrackEntity)
    suspend fun getTrackById(id: String): TrackEntity?
}