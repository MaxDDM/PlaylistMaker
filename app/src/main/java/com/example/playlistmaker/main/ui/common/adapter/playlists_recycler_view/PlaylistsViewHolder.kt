package com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R

class PlaylistsViewHolder(view: View): RecyclerView.ViewHolder(view) {
    private val playlistPic: ImageView = itemView.findViewById(R.id.playlist_pic)
    private val playlistName: TextView = itemView.findViewById(R.id.playlistName)
    private val tracksCount: TextView = itemView.findViewById(R.id.tracksCount)

    fun bind(playlist: PlaylistForRecyclerView) {
        if (playlist.picture != null) {
            playlistPic.setImageURI(playlist.picture)
        } else {
            playlistPic.setImageResource(R.drawable.ic_placeholder)
        }

        playlistName.text = playlist.name
        tracksCount.text = "${playlist.tracksCount} треков"
    }
}