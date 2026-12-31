package com.example.playlistmaker.main.ui.fragment

import android.graphics.Rect
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.MediatorLiveData
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistsAdapter
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.google.gson.Gson
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.math.roundToInt

class PlaylistsFragment : Fragment(), KoinComponent {
    val picturesViewModel: PicturesViewModel by viewModel()
    val playlistsViewModel: PlaylistsViewModel by viewModel()
    val gson: Gson by inject()

    private lateinit var noPlaylistsPic: ImageView
    private lateinit var noPlaylistsText: TextView
    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_playlists, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val addPlaylistBtn = view.findViewById<Button>(R.id.new_playlist_btn)
        noPlaylistsPic = view.findViewById(R.id.noPlaylistsPic)
        noPlaylistsText = view.findViewById(R.id.noPlaylistsText)
        recyclerView = view.findViewById(R.id.playlistsList)

        val spanCount = 2
        val density = resources.displayMetrics.density

        val horizontalSpacing = (8 * density).roundToInt()
        val verticalSpacing = (16 * density).roundToInt()

        recyclerView.layoutManager = GridLayoutManager(requireContext(), spanCount)

        recyclerView.addItemDecoration(object : RecyclerView.ItemDecoration() {
            override fun getItemOffsets(
                outRect: Rect,
                view: View,
                parent: RecyclerView,
                state: RecyclerView.State
            ) {
                val position = parent.getChildAdapterPosition(view)
                outRect.set(0, 0, 0, 0)

                if (position == RecyclerView.NO_POSITION) return

                val column = position % spanCount

                outRect.left = column * horizontalSpacing / spanCount
                outRect.right =
                    horizontalSpacing - (column + 1) * horizontalSpacing / spanCount
                if (position >= spanCount) {
                    outRect.top = verticalSpacing
                }
            }
        })

        addPlaylistBtn.setOnClickListener {
            findNavController().navigate(R.id.action_mediaFragment_to_addPlaylistFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        picturesViewModel.updatePictures()
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val combinedData = MediatorLiveData<Pair<List<Playlist>?, List<Uri?>?>>().apply {
            var lastPlaylists: List<Playlist>? = null
            var lastPictures: List<Uri?>? = null

            addSource(playlistsViewModel.playlists) { playlists ->
                lastPlaylists = playlists
                value = Pair(lastPlaylists, lastPictures)
            }

            addSource(picturesViewModel.pictures) { pictures ->
                lastPictures = pictures as List<Uri?>?
                value = Pair(lastPlaylists, lastPictures)
            }
        }

        combinedData.observe(viewLifecycleOwner) { (playlists, pictures) ->
            if (playlists == null || pictures == null) return@observe

            val pictures1 = pictures.reversed()
            if (playlists.isNotEmpty()) {
                recyclerView.visibility = View.VISIBLE
                noPlaylistsPic.visibility = View.GONE
                noPlaylistsText.visibility = View.GONE

                val playlistsList = playlists.mapIndexed { index, playlist ->
                    PlaylistForRecyclerView(
                        playlist.playlistId,
                        pictures1.getOrNull(index),
                        playlist.name,
                        playlist.descr,
                        playlist.tracksCount
                    )
                }
                recyclerView.adapter = PlaylistsAdapter(playlistsList, R.layout.playlist_view) { clickedPlaylist ->
                    findNavController().navigate(R.id.action_mediaFragment_to_playlistFragment, bundleOf("PLAYLIST" to gson.toJson(clickedPlaylist)))
                }
            } else {
                recyclerView.visibility = View.GONE
                noPlaylistsPic.visibility = View.VISIBLE
                noPlaylistsText.visibility = View.VISIBLE
            }
        }
    }
}