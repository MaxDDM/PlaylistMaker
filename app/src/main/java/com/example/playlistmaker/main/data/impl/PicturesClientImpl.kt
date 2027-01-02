package com.example.playlistmaker.main.data.impl

import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.core.net.toUri
import com.example.playlistmaker.main.data.PicturesClient
import kotlinx.coroutines.flow.flow
import java.io.File
import java.io.FileOutputStream

class PicturesClientImpl(val context: Context) : PicturesClient {
    override suspend fun storePicture(uri: Uri?) {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: return

        if (!storageDir.exists()) {
            storageDir.mkdirs()
        }

        val destinationFile = File(storageDir, getSavedImagesCount().toString())

        try {
            val uriToSave = uri
            if (uriToSave == null) {
                destinationFile.createNewFile()
            } else {
                context.contentResolver.openInputStream(uri as Uri).use { inputStream ->
                    FileOutputStream(destinationFile).use { outputStream ->
                        inputStream?.copyTo(outputStream)
                    }
                }
            }
        } catch (e: Exception) {
            return
        }
    }

    override suspend fun replacePicture(fileName: String, newUri: Uri?) {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: return
        if (!storageDir.exists()) {
            storageDir.mkdirs()
        }
        val destinationFile = File(storageDir, fileName)
        writeUriToFile(newUri, destinationFile)
    }

    private fun writeUriToFile(uri: Uri?, destinationFile: File) {
        try {
            if (uri == null) {
                FileOutputStream(destinationFile).close()
            } else {
                context.contentResolver.openInputStream(uri)?.use { inputStream ->
                    FileOutputStream(destinationFile).use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getPictures() = flow {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            ?: return@flow

        val files = storageDir.listFiles() ?: return@flow

        emit(files.filter { it.isFile }
            .sortedWith { fileA, fileB ->
                val numA = fileA.nameWithoutExtension.toIntOrNull() ?: Int.MAX_VALUE
                val numB = fileB.nameWithoutExtension.toIntOrNull() ?: Int.MAX_VALUE
                numA.compareTo(numB)
            }
            .map { file -> if (file.length() > 0L) Uri.fromFile(file) else null })
    }

    override suspend fun deletePicture(name: String) {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: return
        val fileToDelete = File(storageDir, name)

        if (fileToDelete.exists() && fileToDelete.isFile) {
            fileToDelete.delete()
        }

        val remainingFiles = storageDir.listFiles()
            ?.filter { it.isFile }
            ?.sortedBy { it.nameWithoutExtension.toIntOrNull() ?: Int.MAX_VALUE }
            ?: return

        remainingFiles.forEachIndexed { index, file ->
            val targetFile = File(storageDir, index.toString())
            if (file.name != targetFile.name) {
                file.renameTo(targetFile)
            }
        }
    }

    override suspend fun getPicture(fileName: String): Uri? {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val imageFile = File(storageDir, fileName)
        return if (imageFile.exists() && imageFile.length() > 0L) {
            Uri.fromFile(imageFile)
        } else {
            null
        }
    }

    override suspend fun getSavedImagesCount(): Int {
        val storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: return 0
        val files = storageDir.listFiles() ?: return 0

        return files.count { it.isFile }
    }
}