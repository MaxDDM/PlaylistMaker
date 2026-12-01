package com.example.playlistmaker.main.ui.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.ui.view_model.FavouritesViewModel
import com.example.playlistmaker.player.ui.activity.AudioPlayerFragment
import com.example.playlistmaker.search.domain.models.Track
import com.example.playlistmaker.search.ui.common.adapter.track_adapter.TrackAdapter
import com.google.gson.Gson
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavouritesFragment : Fragment() {
    private val viewModel: FavouritesViewModel by viewModel()
    private var trackAdapter = TrackAdapter(listOf()) { track ->
        if (clickDebounce()) {
            goToAudioPlayer(track)
        }
    }

    private var isClickAllowed = true
    private var clickJob: Job? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_favourites, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.trackList)
        val emptyPic = view.findViewById<ImageView>(R.id.empty_pic)
        val emptyText = view.findViewById<TextView>(R.id.empty_text)

        recyclerView.adapter = trackAdapter

        viewModel.tracks.observe(viewLifecycleOwner) {
            trackAdapter.updateTracks(it)
            Log.d("FavouritesFragment", "Получено треков: ${it.size}")

            if (it.isEmpty()) {
                recyclerView.visibility = View.GONE
                emptyPic.visibility = View.VISIBLE
                emptyText.visibility = View.VISIBLE
            } else {
                recyclerView.visibility = View.VISIBLE
                emptyPic.visibility = View.GONE
                emptyText.visibility = View.GONE
            }
        }
    }

    private fun clickDebounce() : Boolean {
        val current = isClickAllowed
        if (isClickAllowed) {
            isClickAllowed = false

            clickJob = lifecycleScope.launch {
                delay(CLICK_DEBOUNCE_DELAY)
                isClickAllowed = true
            }
        }
        return current
    }

    private fun goToAudioPlayer(track: Track) {
        val jsonString = Gson().toJson(track)

        findNavController().navigate(R.id.action_mediaFragment_to_audioPlayerFragment, AudioPlayerFragment.Companion.createArgs(jsonString))
    }

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 1000L
    }
}