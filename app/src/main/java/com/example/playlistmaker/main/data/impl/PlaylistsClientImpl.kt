package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.PlaylistsClient
import kotlinx.coroutines.flow.Flow

class PlaylistsClientImpl(val database: PlaylistsDatabase) : PlaylistsClient {
    override suspend fun insertNewPlaylist(playlist: PlaylistsEntity) {
        database.getPlaylistsTracksDao().insertNewPlaylist(playlist)
    }

    override fun getPlaylists(): Flow<List<PlaylistsEntity>> {
        return database.getPlaylistsTracksDao().getPlaylists()
    }

    override suspend fun deletePlaylist(playlist: PlaylistsEntity) {
        database.getPlaylistsTracksDao().deletePlaylist(playlist)
    }

    override suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity? {
        return database.getPlaylistsTracksDao().getPlaylistById(playlistId)
    }

    override suspend fun addTrackToPlaylist(playlistId: Int, track: TrackEntity) {
        database.getPlaylistsTracksDao().addTrackToPlaylist(playlistId, track)
    }

    override suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        database.getPlaylistsTracksDao().removeTrackFromPlaylist(playlistId, trackId)
    }

    override suspend fun getPlaylistsCount(): Int {
        return database.getPlaylistsTracksDao().getPlaylistsCount()
    }

    override suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        return database.getPlaylistsTracksDao().isTrackInPlaylist(playlistId, trackId)
    }
}