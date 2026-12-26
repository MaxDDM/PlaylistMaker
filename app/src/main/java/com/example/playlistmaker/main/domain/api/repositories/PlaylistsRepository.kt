package com.example.playlistmaker.main.domain.api.repositories

import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    suspend fun insertNewPlaylist(playlist: PlaylistsEntity)
    fun getPlaylists(): Flow<List<PlaylistsEntity>>
    suspend fun deletePlaylist(playlist: PlaylistsEntity)
    suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity?
    suspend fun addTrackToPlaylist(playlistId: Int, track: TrackEntity)
    suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String)
    suspend fun getPlaylistsCount(): Int
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean
}