package com.example.playlistmaker.main.domain.api.interactors

import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface TracksInteractor {
    suspend fun insertNewTrack(track: Track)
    fun getTracks(): Flow<List<Track?>>
    suspend fun deleteTrack(track: Track)
    suspend fun getTrackById(id: String): Track?
}