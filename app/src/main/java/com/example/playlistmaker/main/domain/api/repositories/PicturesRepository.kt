package com.example.playlistmaker.main.domain.api.repositories

import android.net.Uri
import kotlinx.coroutines.flow.Flow

interface PicturesRepository {
    suspend fun storePicture(uri: Uri?, id: Long)
    fun getPictures(): Flow<List<Uri?>>
    suspend fun deletePicture(name: String)
    suspend fun getPicture(fileName: String): Uri?
    suspend fun getSavedImagesCount(): Int
    suspend fun replacePicture(fileName: String, newUri: Uri?)
}