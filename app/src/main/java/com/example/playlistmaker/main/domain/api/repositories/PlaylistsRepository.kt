package com.example.playlistmaker.main.domain.api.repositories

import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    suspend fun insertNewPlaylist(playlist: Playlist)
    fun getPlaylists(): Flow<List<Playlist>>
    suspend fun deletePlaylist(playlist: Playlist)
    suspend fun getPlaylistById(playlistId: Int): Playlist?
    suspend fun addTrackToPlaylist(playlistId: Int, track: Track)
    suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String)
    suspend fun getPlaylistsCount(): Int
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean
}