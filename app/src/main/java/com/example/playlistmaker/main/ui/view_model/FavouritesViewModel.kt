package com.example.playlistmaker.main.ui.view_model

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.main.domain.api.interactors.TracksInteractor
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FavouritesViewModel(val interactor: TracksInteractor) : ViewModel() {
    val tracks: LiveData<List<Track?>> =
        interactor.getTracks().asLiveData()

    fun insertNewTrack(track: Track) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.insertNewTrack(track)
        }
    }

    fun deleteTrack(track: Track) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.deleteTrack(track)
        }
    }

    fun getTrackById(id: String) = liveData {
        emit(interactor.getTrackById(id))
    }
}