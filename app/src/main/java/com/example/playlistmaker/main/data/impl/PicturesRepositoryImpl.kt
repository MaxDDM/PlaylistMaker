package com.example.playlistmaker.main.data.impl

import android.net.Uri
import com.example.playlistmaker.main.data.PicturesClient
import com.example.playlistmaker.main.domain.api.repositories.PicturesRepository
import kotlinx.coroutines.flow.Flow

class PicturesRepositoryImpl(val client: PicturesClient) : PicturesRepository {
    override suspend fun storePicture(uri: Uri?, id: Long) {
        client.storePicture(uri, id)
    }

    override fun getPictures(): Flow<List<Uri?>> {
        return client.getPictures()
    }

    override suspend fun deletePicture(name: String) {
        client.deletePicture(name)
    }

    override suspend fun getPicture(fileName: String): Uri? {
        return client.getPicture(fileName)
    }

    override suspend fun getSavedImagesCount(): Int {
        return client.getSavedImagesCount()
    }

    override suspend fun replacePicture(fileName: String, newUri: Uri?) {
        client.replacePicture(fileName, newUri)
    }
}