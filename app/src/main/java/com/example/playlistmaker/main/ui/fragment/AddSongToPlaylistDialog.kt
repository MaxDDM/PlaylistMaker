package com.example.playlistmaker.main.ui.fragment

import android.app.Dialog
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.MediatorLiveData
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistsAdapter
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.player.ui.view_model.PlayerViewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf
import kotlin.collections.isNotEmpty
import kotlin.collections.mapIndexed
import kotlin.collections.reversed

class AddSongToPlaylistDialog : BottomSheetDialogFragment() {
    val picturesViewModel: PicturesViewModel by viewModel()
    val playlistsViewModel: PlaylistsViewModel by viewModel()
    private val playerViewModel: PlayerViewModel by viewModel {
        parametersOf(jsonTrack)
    }
    private var jsonTrack: String? = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.add_song_to_playlist_bottom_sheet_layout, container, false)
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState) as BottomSheetDialog
        dialog.setOnShowListener { dialogInterface ->
            val bottomSheetDialog = dialogInterface as BottomSheetDialog
            val bottomSheet = bottomSheetDialog.findViewById<View>(
                com.google.android.material.R.id.design_bottom_sheet
            )
            bottomSheet?.setBackgroundResource(android.R.color.transparent)
        }
        return dialog
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        jsonTrack = arguments?.getString("TRACK").orEmpty()

        val addPlaylistBtn = view.findViewById<Button>(R.id.new_playlist_btn)
        addPlaylistBtn.setOnClickListener {
            findNavController().navigate(R.id.action_addSongToPlaylistDialog_to_addPlaylistFragment)
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.playlistsRecyclerView)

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
                val playlistsList = playlists.mapIndexed { index, playlist ->
                    PlaylistForRecyclerView(
                        playlist.playlistId,
                        pictures1.getOrNull(index),
                        playlist.name,
                        playlist.descr,
                        playlist.tracksCount
                    )
                }
                recyclerView.adapter = PlaylistsAdapter(playlistsList, R.layout.playlist_view_for_bottom_sheet) {clickedPlaylist ->
                    playerViewModel.observeTrack().observe(viewLifecycleOwner) { track ->
                        playlistsViewModel.isTrackInPlaylist(clickedPlaylist.id, track.trackId).observe(viewLifecycleOwner) { flag ->
                            if (!flag) {
                                playlistsViewModel.addTrackToPlaylist(clickedPlaylist.id, track)
                                Toast.makeText(requireContext(), "Добавлено в плейлист ${clickedPlaylist.name}", Toast.LENGTH_LONG).show()
                                findNavController().navigateUp()
                            } else {
                                Toast.makeText(requireContext(), "Трек уже добавлен в плейлист ${clickedPlaylist.name}", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        picturesViewModel.updatePictures()
    }

    companion object {
        const val TAG = "addSongBottomSheet"
    }
}