package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.PlaylistsClient
import kotlinx.coroutines.flow.Flow

class PlaylistsClientImpl(val database: PlaylistsDatabase) : PlaylistsClient {
    private val dao = database.getPlaylistsTracksDao()

    override suspend fun insertNewPlaylist(playlist: PlaylistsEntity): Long {
        return dao.insertNewPlaylist(playlist)
    }

    override suspend fun updatePlaylist(playlist: PlaylistsEntity) {
        dao.updatePlaylist(playlist)
    }

    override fun getPlaylists(): Flow<List<PlaylistsEntity>> {
        return dao.getPlaylists()
    }

    override suspend fun deletePlaylist(playlist: PlaylistsEntity) {
        dao.deletePlaylist(playlist)
    }

    override suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity? {
        return dao.getPlaylistById(playlistId)
    }

    override suspend fun getPlaylistsCount(): Int {
        return dao.getPlaylistsCount()
    }

    override suspend fun updateTracksCount(playlistId: Int, count: Int) {
        dao.updateTracksCount(playlistId, count)
    }

    override suspend fun insertTrackToPlaylistTable(track: PlaylistTrackEntity): Long {
        return dao.insertTrackToPlaylistTable(track)
    }

    override suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String): Int {
        return dao.deleteTrackAndUpdateCount(playlistId, trackId)
    }

    override fun getTracksForPlaylist(playlistId: Int): Flow<List<PlaylistTrackEntity>> {
        return dao.getTracksForPlaylist(playlistId)
    }

    override suspend fun getTracksCountInPlaylist(playlistId: Int): Int {
        return dao.getTracksCountInPlaylist(playlistId)
    }

    override suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        return dao.isTrackInPlaylist(playlistId, trackId)
    }
}