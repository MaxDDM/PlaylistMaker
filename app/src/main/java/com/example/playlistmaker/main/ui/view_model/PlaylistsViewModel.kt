package com.example.playlistmaker.main.ui.view_model

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.main.data.impl.PlaylistTrackEntity
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.domain.api.interactors.PlaylistsInteractor
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PlaylistsViewModel(val interactor: PlaylistsInteractor) : ViewModel() {

    val playlists: LiveData<List<Playlist>> = interactor.getPlaylists().asLiveData()

    fun insertNewPlaylist(playlist: Playlist) = liveData(Dispatchers.IO) {
        interactor.insertNewPlaylist(playlist)
        emit(true)
    }

    fun deletePlaylist(playlist: Playlist) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.deletePlaylist(playlist)
        }
    }

    fun getPlaylistById(playlistId: Int) = liveData(Dispatchers.IO) {
        emit(interactor.getPlaylistById(playlistId))
    }

    fun addTrackToPlaylist(playlistId: Int, track: Track) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.addTrackToPlaylist(playlistId, track)
        }
    }

    fun removeTrackFromPlaylist(playlistId: Int, trackId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.removeTrackFromPlaylist(playlistId, trackId)
        }
    }

    fun getPlaylistsCount() = liveData(Dispatchers.IO) {
        emit(interactor.getPlaylistsCount())
    }

    fun isTrackInPlaylist(playlistId: Int, trackId: String) = liveData {
        emit(interactor.isTrackInPlaylist(playlistId, trackId))
    }

    fun getTracksForPlaylist(playlistId: Int): LiveData<List<Track>> {
        return interactor.getTracksForPlaylist(playlistId).asLiveData(viewModelScope.coroutineContext)
    }

    fun deleteTrackFromPlaylistTable(playlistId: Int, trackId: String) {
        viewModelScope.launch(Dispatchers.IO) {
           interactor.deleteTrackFromPlaylistTable(playlistId, trackId)
        }
    }

    fun updatePlaylist(playlist: Playlist) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.updatePlaylist(playlist)
        }
    }
}