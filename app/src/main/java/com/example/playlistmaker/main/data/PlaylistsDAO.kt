package com.example.playlistmaker.main.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistsDAO {
    @Insert(entity = PlaylistsEntity::class, onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewPlaylist(playlist: PlaylistsEntity)

    @Query("SELECT * FROM playlist_tracks_entity ORDER BY rowid DESC")
    fun getPlaylists(): Flow<List<PlaylistsEntity>>

    @Delete(entity = PlaylistsEntity::class)
    suspend fun deletePlaylist(playlist: PlaylistsEntity)

    @Query("SELECT * FROM playlist_tracks_entity WHERE playlistId = :playlistId")
    suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity?

    @Transaction
    suspend fun addTrackToPlaylist(playlistId: Int, track: TrackEntity) {
        val playlist = getPlaylistById(playlistId) ?: return
        if (playlist.tracks.none { it.trackId == track.trackId }) {
            val updatedTracks = playlist.tracks + track
            insertNewPlaylist(playlist.copy(tracks = updatedTracks))
        }
    }

    @Transaction
    suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        val playlist = getPlaylistById(playlistId) ?: return
        val updatedTracks = playlist.tracks.filterNot { it.trackId == trackId }
        insertNewPlaylist(playlist.copy(tracks = updatedTracks))
    }

    @Query("SELECT COUNT(*) FROM playlist_tracks_entity")
    suspend fun getPlaylistsCount(): Int

    @Transaction
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        val playlist = getPlaylistById(playlistId) ?: return false
        return playlist.tracks.any { it.trackId == trackId }
    }
}