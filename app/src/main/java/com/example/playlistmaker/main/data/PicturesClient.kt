package com.example.playlistmaker.main.data

import android.net.Uri
import kotlinx.coroutines.flow.Flow

interface PicturesClient {
    suspend fun storePicture(uri: Uri?, id: Long)
    fun getPictures(): Flow<List<Uri?>>
    suspend fun deletePicture(name: String)
    suspend fun getPicture(fileName: String): Uri?
    suspend fun getSavedImagesCount(): Int
    suspend fun replacePicture(fileName: String, newUri: Uri?)
}