package com.example.playlistmaker.main.ui.view_model

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.main.domain.api.interactors.PicturesInteractor
import com.example.playlistmaker.main.domain.models.Playlist
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PicturesViewModel(val interactor: PicturesInteractor) : ViewModel() {

    private val _pictures = MutableLiveData<List<Uri?>>()
    val pictures: LiveData<List<Uri?>> = _pictures

    fun storePicture(uri: Uri?) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.storePicture(uri)
        }
    }

    fun deletePicture(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.deletePicture(name)
        }
    }

    fun getPicture(fileName: String) = liveData(Dispatchers.IO) {
        emit(interactor.getPicture(fileName))
    }

    fun getPicturesForPlaylists(playlists: List<Playlist>) = liveData(Dispatchers.IO) {
        val picturesMap = playlists.associate { playlist ->
            playlist.playlistId to interactor.getPicture(playlist.playlistId.toString())
        }
        emit(picturesMap)
    }

    fun getSavedImagesCount() = liveData(Dispatchers.IO) {
        emit(interactor.getSavedImagesCount())
    }

    fun updatePictures() {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.getPictures().collect { list ->
                _pictures.postValue(list)
            }
        }
    }

    fun replacePicture(fileName: String, newUri: Uri?) {
        viewModelScope.launch(Dispatchers.IO) {
            interactor.replacePicture(fileName, newUri)
        }
    }
}