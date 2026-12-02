package com.example.playlistmaker.main.domain.impl

import com.example.playlistmaker.main.domain.api.interactors.TracksInteractor
import com.example.playlistmaker.main.domain.api.repositories.TracksRepository
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

class TracksInteractorImpl(val repository: TracksRepository) : TracksInteractor {
    override suspend fun insertNewTrack(track: Track) {
        repository.insertNewTrack(track)
    }

    override fun getTracks(): Flow<List<Track?>> {
        return repository.getTracks()
    }

    override suspend fun deleteTrack(track: Track) {
        repository.deleteTrack(track)
    }

    override suspend fun getTrackById(id: String): Track? {
        return repository.getTrackById(id)
    }
}