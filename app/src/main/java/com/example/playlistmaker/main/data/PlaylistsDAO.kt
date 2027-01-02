package com.example.playlistmaker.main.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.playlistmaker.main.data.impl.PlaylistTrackEntity
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistsDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewPlaylist(playlist: PlaylistsEntity): Long
    @Update
    suspend fun updatePlaylist(playlist: PlaylistsEntity)
    @Query("SELECT * FROM playlists_entity ORDER BY playlistId DESC")
    fun getPlaylists(): Flow<List<PlaylistsEntity>>

    @Delete
    suspend fun deletePlaylist(playlist: PlaylistsEntity)

    @Query("SELECT * FROM playlists_entity WHERE playlistId = :playlistId")
    suspend fun getPlaylistById(playlistId: Int): PlaylistsEntity?

    @Query("SELECT COUNT(*) FROM playlists_entity")
    suspend fun getPlaylistsCount(): Int

    @Query("UPDATE playlists_entity SET tracksCount = :count WHERE playlistId = :playlistId")
    suspend fun updateTracksCount(playlistId: Int, count: Int)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTrackToPlaylistTable(track: PlaylistTrackEntity): Long

    @Query("DELETE FROM playlist_tracks_table WHERE playlistId = :playlistId AND trackId = :trackId")
    suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String): Int

    @Query("UPDATE playlists_entity SET tracksCount = MAX(0, tracksCount - 1) WHERE playlistId = :playlistId")
    suspend fun decrementTracksCount(playlistId: Int)

    @Transaction
    suspend fun deleteTrackAndUpdateCount(playlistId: Int, trackId: String): Int {
        val deletedRows = deleteTrackFromPlaylistTable(playlistId, trackId)
        if (deletedRows > 0) {
            decrementTracksCount(playlistId)
        }
        return deletedRows
    }

    @Query("SELECT * FROM playlist_tracks_table WHERE playlistId = :playlistId ORDER BY addedAt DESC")
    fun getTracksForPlaylist(playlistId: Int): Flow<List<PlaylistTrackEntity>>

    @Query("SELECT COUNT(*) FROM playlist_tracks_table WHERE playlistId = :playlistId")
    suspend fun getTracksCountInPlaylist(playlistId: Int): Int

    @Query("SELECT EXISTS(SELECT 1 FROM playlist_tracks_table WHERE playlistId = :playlistId AND trackId = :trackId)")
    suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean
}

