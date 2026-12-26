package com.example.playlistmaker.main.domain.impl

import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.main.domain.api.interactors.PlaylistsInteractor
import com.example.playlistmaker.main.domain.api.repositories.PlaylistsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class PlaylistsInteractorImpl(val repository: PlaylistsRepository) : PlaylistsInteractor {
    override suspend fun insertNewPlaylist(playlist: PlaylistsEntity) {
        repository.insertNewPlaylist(playlist)
    }

    override fun getPlaylists(): Flow<List<PlaylistsEntity>> {
        return repository.getPlaylists().flowOn(Dispatchers.IO)
    }

    override suspend fun deletePlaylist(playlist: PlaylistsEntity) {
        repository.deletePlaylist(playlist)
    }

    override suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity? {
        return repository.getPlaylistById(playlistId)
    }

    override suspend fun addTrackToPlaylist(playlistId: Int, track: TrackEntity) {
        return repository.addTrackToPlaylist(playlistId, track)
    }

    override suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        repository.removeTrackFromPlaylist(playlistId, trackId)
    }

    override suspend fun getPlaylistsCount(): Int {
        return repository.getPlaylistsCount()
    }

    override suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        return repository.isTrackInPlaylist(playlistId, trackId)
    }
}