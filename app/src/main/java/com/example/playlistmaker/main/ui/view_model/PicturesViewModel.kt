package com.example.playlistmaker.main.ui.view_model

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.main.domain.api.interactors.PicturesInteractor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PicturesViewModel(val interactor: PicturesInteractor) : ViewModel() {

    val pictures: LiveData<List<Uri?>> = interactor.getPictures().asLiveData()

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

    fun getSavedImagesCount() = liveData(Dispatchers.IO) {
        emit(interactor.getSavedImagesCount())
    }
}