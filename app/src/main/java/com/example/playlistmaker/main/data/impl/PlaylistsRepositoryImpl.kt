package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.PlaylistsClient
import com.example.playlistmaker.main.domain.api.repositories.PlaylistsRepository
import kotlinx.coroutines.flow.Flow

class PlaylistsRepositoryImpl(val client: PlaylistsClient) : PlaylistsRepository {
    override suspend fun insertNewPlaylist(playlist: PlaylistsEntity) {
        client.insertNewPlaylist(playlist)
    }

    override fun getPlaylists(): Flow<List<PlaylistsEntity>> {
        return client.getPlaylists()
    }

    override suspend fun deletePlaylist(playlist: PlaylistsEntity) {
        client.deletePlaylist(playlist)
    }

    override suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity? {
        return client.getPlaylistById(playlistId)
    }

    override suspend fun addTrackToPlaylist(playlistId: Int, track: TrackEntity) {
        client.addTrackToPlaylist(playlistId, track)
    }

    override suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        client.removeTrackFromPlaylist(playlistId, trackId)
    }

    override suspend fun getPlaylistsCount(): Int {
        return client.getPlaylistsCount()
    }

    override suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        return client.isTrackInPlaylist(playlistId, trackId)
    }
}