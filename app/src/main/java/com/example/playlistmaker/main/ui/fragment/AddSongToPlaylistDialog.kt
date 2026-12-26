package com.example.playlistmaker.main.ui.fragment

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.data.impl.TrackEntity
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistsAdapter
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.player.ui.view_model.PlayerViewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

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
        playlistsViewModel.playlists.observe(viewLifecycleOwner) { playlists ->
            picturesViewModel.pictures.observe(viewLifecycleOwner) { pictures ->
                val playlistsList: List<PlaylistForRecyclerView> = playlists.zip(pictures) { playlist, picture ->
                    PlaylistForRecyclerView(playlist.playlistId, picture, playlist.name, playlist.tracks.size)
                }
                recyclerView.adapter = PlaylistsAdapter(playlistsList, R.layout.playlist_view_for_bottom_sheet) {clickedPlaylist ->
                    playerViewModel.observeTrack().observe(viewLifecycleOwner) { track ->
                        playlistsViewModel.isTrackInPlaylist(clickedPlaylist.id, track.trackId).observe(viewLifecycleOwner) { flag ->
                            if (!flag) {
                                playlistsViewModel.addTrackToPlaylist(clickedPlaylist.id, TrackEntity(track.trackId, track.trackName, track.artistName, track.trackTime, track.artworkUrl100, track.collectionName, track.releaseDate, track.primaryGenreName, track.country, track.previewUrl))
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

    companion object {
        const val TAG = "addSongBottomSheet"
    }
}