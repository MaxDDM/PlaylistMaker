package com.example.playlistmaker.search.ui.common.adapter.track_adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.search.domain.models.Track

class TrackAdapter(private var tracks: List<Track>?, private val onItemClick: (Track) -> Unit, private val onItemLongClick: ((Track) -> Unit)? = null) : RecyclerView.Adapter<TrackViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrackViewHolder {
        return TrackViewHolder(parent)
    }

    override fun onBindViewHolder(holder: TrackViewHolder, position: Int) {
        holder.bind(tracks!!.get(position))

        holder.itemView.setOnClickListener { onItemClick(tracks!!.get(position)) }

        holder.itemView.setOnLongClickListener {
            onItemLongClick?.invoke(tracks!!.get(position))
            true
        }
    }

    override fun getItemCount(): Int {
        return tracks?.size ?: 0
    }

    fun updateTracks(newTracks: List<Track>?) {
        this.tracks = newTracks
        notifyDataSetChanged()
    }
}