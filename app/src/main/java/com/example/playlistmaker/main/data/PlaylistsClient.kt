package com.example.playlistmaker.main.data

import androidx.room.Query
import com.example.playlistmaker.main.data.impl.PlaylistTrackEntity
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import kotlinx.coroutines.flow.Flow

interface PlaylistsClient {
    suspend fun insertNewPlaylist(playlist: PlaylistsEntity): Long
    suspend fun updatePlaylist(playlist: PlaylistsEntity)
    fun getPlaylists(): Flow<List<PlaylistsEntity>>
    suspend fun deletePlaylist(playlist: PlaylistsEntity)
    suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity?
    suspend fun getPlaylistsCount(): Int
    suspend fun updateTracksCount(playlistId: Int, count: Int)

    suspend fun insertTrackToPlaylistTable(track: PlaylistTrackEntity): Long
    suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String): Int
    fun getTracksForPlaylist(playlistId: Int): Flow<List<PlaylistTrackEntity>>
    suspend fun getTracksCountInPlaylist(playlistId: Int): Int
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean
}