package com.example.playlistmaker.main.domain.impl

import com.example.playlistmaker.main.data.impl.PlaylistTrackEntity
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.main.domain.api.interactors.PlaylistsInteractor
import com.example.playlistmaker.main.domain.api.repositories.PlaylistsRepository
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class PlaylistsInteractorImpl(val repository: PlaylistsRepository) : PlaylistsInteractor {
    override suspend fun insertNewPlaylist(playlist: Playlist): Long {
        return repository.insertNewPlaylist(playlist)
    }

    override suspend fun updatePlaylist(playlist: Playlist) {
        repository.updatePlaylist(playlist)
    }

    override fun getPlaylists(): Flow<List<Playlist>> {
        return repository.getPlaylists().flowOn(Dispatchers.IO)
    }

    override suspend fun deletePlaylist(playlist: Playlist) {
        repository.deletePlaylist(playlist)
    }

    override suspend fun getPlaylistById(playlistId: Int): Playlist? {
        return repository.getPlaylistById(playlistId)
    }

    override suspend fun addTrackToPlaylist(playlistId: Int, track: Track) {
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

    override fun getTracksForPlaylist(playlistId: Int): Flow<List<Track>> {
        return repository.getTracksForPlaylist(playlistId).flowOn(Dispatchers.IO)
    }

    override suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String) {
        repository.deleteTrackFromPlaylistTable(playlistId, trackId)
    }
}