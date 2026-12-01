package com.example.playlistmaker.main.data.impl

import android.content.Context
import androidx.room.Room
import com.example.playlistmaker.main.data.TracksClient
import com.example.playlistmaker.search.domain.models.Track
import kotlinx.coroutines.flow.Flow

class TracksClientImpl(val context: Context, val database: TrackDatabase) : TracksClient {

    override suspend fun storeTrack(data: Track) {
        database.getTracksDao().insertNewTrack(data)
    }

    override fun getTracks(): Flow<List<Track>> {
        return database.getTracksDao().getTracks()
    }

    override suspend fun deleteTrack(track: Track) {
        database.getTracksDao().deleteTrack(track)
    }

    override suspend fun getTrackById(id: String): Track? {
        return database.getTracksDao().getTrackById(id)
    }
}