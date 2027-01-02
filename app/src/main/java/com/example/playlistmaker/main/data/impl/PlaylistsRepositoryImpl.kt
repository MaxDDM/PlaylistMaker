package com.example.playlistmaker.main.data.impl

import com.example.playlistmaker.main.data.PlaylistsClient
import com.example.playlistmaker.main.domain.api.repositories.PlaylistsRepository
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaylistsRepositoryImpl(val client: PlaylistsClient) : PlaylistsRepository {

    override suspend fun insertNewPlaylist(playlist: Playlist): Long {
        return client.insertNewPlaylist(PlaylistsEntity(playlist.playlistId, playlist.name, playlist.descr, playlist.tracksCount))
    }

    override suspend fun updatePlaylist(playlist: Playlist) {
        client.updatePlaylist(PlaylistsEntity(playlist.playlistId, playlist.name, playlist.descr, playlist.tracksCount))
    }

    override fun getPlaylists(): Flow<List<Playlist>> {
        return client.getPlaylists().map { entities ->
            entities.map { entity ->
                Playlist(
                    playlistId = entity.playlistId,
                    name = entity.name,
                    descr = entity.descr,
                    tracksCount = entity.tracksCount
                )
            }
        }
    }

    override suspend fun deletePlaylist(playlist: Playlist) {
        client.deletePlaylist(PlaylistsEntity(playlist.playlistId, playlist.name, playlist.descr, playlist.tracksCount))
    }

    override suspend fun getPlaylistById(playlistId: Int): Playlist? {
        val res = client.getPlaylistById(playlistId) ?: return null
        return Playlist(res.playlistId, res.name, res.descr, res.tracksCount)
    }

    override suspend fun addTrackToPlaylist(playlistId: Int, track: Track) {
        val trackEntity = PlaylistTrackEntity(
            playlistId = playlistId,
            trackId = track.trackId,
            trackName = track.trackName,
            artistName = track.artistName,
            trackTime = track.trackTime,
            artworkUrl100 = track.artworkUrl100,
            collectionName = track.collectionName,
            releaseDate = track.releaseDate,
            primaryGenreName = track.primaryGenreName,
            country = track.country,
            previewUrl = track.previewUrl
        )
        val insertedRowId = client.insertTrackToPlaylistTable(trackEntity)
        if (insertedRowId != -1L) {
            val newCount = client.getTracksCountInPlaylist(playlistId)
            client.updateTracksCount(playlistId, newCount)
        }
    }

    override suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        client.deleteTrackFromPlaylistTable(playlistId, trackId)
    }

    override suspend fun getPlaylistsCount(): Int {
        return client.getPlaylistsCount()
    }

    override suspend fun isTrackInPlaylist(playlistId: Int, trackId: String): Boolean {
        return client.isTrackInPlaylist(playlistId, trackId)
    }

    override fun getTracksForPlaylist(playlistId: Int): Flow<List<Track>> {
        return client.getTracksForPlaylist(playlistId).map { entities ->
            entities.map { entity ->
                Track(
                    trackId = entity.trackId,
                    trackName = entity.trackName,
                    artistName = entity.artistName,
                    trackTime = entity.trackTime,
                    artworkUrl100 = entity.artworkUrl100,
                    collectionName = entity.collectionName,
                    releaseDate = entity.releaseDate,
                    primaryGenreName = entity.primaryGenreName ?: "",
                    country = entity.country ?: "",
                    previewUrl = entity.previewUrl ?: ""
                )
            }
        }
    }

    override suspend fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String) {
        client.deleteTrackFromPlaylistTable(playlistId, trackId)
    }
}
