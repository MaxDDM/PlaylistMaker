package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.TracksClient
import com.example.playlistmaker.main.domain.api.repositories.TracksRepository
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class TracksRepositoryImpl(val tracksClient: TracksClient) : TracksRepository {
    override suspend fun insertNewTrack(track: Track) {
        tracksClient.storeTrack(track)
    }

    override fun getTracks(): Flow<List<Track>> {
        return tracksClient.getTracks()
    }

    override suspend fun deleteTrack(track: Track) {
        tracksClient.deleteTrack(track)
    }

    override suspend fun getTrackById(id: String): Track? {
        return tracksClient.getTrackById(id)
    }
}