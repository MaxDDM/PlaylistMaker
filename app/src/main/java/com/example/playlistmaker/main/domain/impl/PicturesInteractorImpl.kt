package com.example.playlistmaker.main.domain.impl

import android.net.Uri
import com.example.playlistmaker.main.domain.api.interactors.PicturesInteractor
import com.example.playlistmaker.main.domain.api.repositories.PicturesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class PicturesInteractorImpl(val repository: PicturesRepository) : PicturesInteractor {
    override suspend fun storePicture(uri: Uri?, id: Long) {
        repository.storePicture(uri, id)
    }

    override fun getPictures(): Flow<List<Uri?>> {
        return repository.getPictures().flowOn(Dispatchers.IO)
    }

    override suspend fun deletePicture(name: String) {
        repository.deletePicture(name)
    }

    override suspend fun getPicture(fileName: String): Uri? {
        return repository.getPicture(fileName)
    }

    override suspend fun getSavedImagesCount(): Int {
        return repository.getSavedImagesCount()
    }

    override suspend fun replacePicture(fileName: String, newUri: Uri?) {
        repository.replacePicture(fileName, newUri)
    }
}