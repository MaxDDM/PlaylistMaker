package com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.data.impl.PlaylistsEntity

class PlaylistsAdapter(private val playlists: List<PlaylistForRecyclerView>, val resource: Int, private val onItemClick: (PlaylistForRecyclerView) -> Unit): RecyclerView.Adapter<PlaylistsViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaylistsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(resource, parent, false)
        return PlaylistsViewHolder(view)
    }

    override fun getItemCount(): Int {
        return playlists.size
    }

    override fun onBindViewHolder(holder: PlaylistsViewHolder, position: Int) {
        holder.bind(playlists[position])

        holder.itemView.setOnClickListener {
            onItemClick(playlists[position])
        }
    }
}