package com.example.playlistmaker.main.domain.api.interactors

import com.example.playlistmaker.main.data.impl.PlaylistTrackEntity
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface PlaylistsInteractor {
    suspend fun insertNewPlaylist(playlist: Playlist): Long
    suspend fun updatePlaylist(playlist: Playlist)
    fun getPlaylists(): Flow<List<Playlist>>
    suspend fun deletePlaylist(playlist: Playlist)
    suspend fun getPlaylistById(playlistId: Int): Playlist?
    suspend fun addTrackToPlaylist(playlistId: Int, track: Track)
    suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String)
    suspend fun getPlaylistsCount(): Int
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean
    fun getTracksForPlaylist(playlistId: Int): Flow<List<Track>>
    suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String)
}