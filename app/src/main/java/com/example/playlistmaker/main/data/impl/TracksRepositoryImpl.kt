package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.TracksClient
import com.example.playlistmaker.main.domain.api.repositories.TracksRepository
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class TracksRepositoryImpl(val tracksClient: TracksClient) : TracksRepository {
    override suspend fun insertNewTrack(track: Track) {
        tracksClient.storeTrack(trackToTrackEntity(track))
    }

    override fun getTracks(): Flow<List<Track?>> {
        return tracksClient.getTracks().map { entityList -> entityList.map {track -> trackEntityToTrack(track)}}
    }

    override suspend fun deleteTrack(track: Track) {
        tracksClient.deleteTrack(trackToTrackEntity(track))
    }

    override suspend fun getTrackById(id: String): Track? {
        return trackEntityToTrack(tracksClient.getTrackById(id))
    }

    private fun trackToTrackEntity(track: Track): TrackEntity {
        return TrackEntity(track.trackId, track.trackName, track.artistName, track.trackTime, track.artworkUrl100, track.collectionName, track.releaseDate, track.primaryGenreName, track.country, track.previewUrl)
    }

    private fun trackEntityToTrack(track: TrackEntity?): Track? {
        if (track != null) {
            return Track(track.trackId, track.trackName, track.artistName, track.trackTime, track.artworkUrl100, track.collectionName, track.releaseDate, track.primaryGenreName, track.country, track.previewUrl)
        }
        return null
    }
}