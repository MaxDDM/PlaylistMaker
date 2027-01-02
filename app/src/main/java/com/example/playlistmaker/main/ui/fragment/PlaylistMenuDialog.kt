package com.example.playlistmaker.main.ui.fragment

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.example.playlistmaker.R
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.search.domain.models.Track
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.gson.Gson
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class PlaylistMenuDialog : BottomSheetDialogFragment(), KoinComponent {
    val playlistsViewModel: PlaylistsViewModel by activityViewModel()
    val picturesViewModel: PicturesViewModel by activityViewModel()
    val gson : Gson by inject()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.playlist_menu_bottom_sheet_layout, container, false)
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

        val playlist = gson.fromJson(arguments?.getString("PLAYLIST"), PlaylistForRecyclerView::class.java)

        val playlistPic = view.findViewById<ImageView>(R.id.playlistImageView)
        val playlistName = view.findViewById<TextView>(R.id.playlistName)
        val tracksCount = view.findViewById<TextView>(R.id.playlistTracksCount)
        val shareBtn = view.findViewById<TextView>(R.id.shareBtn)
        val editBtn = view.findViewById<TextView>(R.id.editBtn)
        val deleteBtn = view.findViewById<TextView>(R.id.deleteBtn)

        playlistPic.setImageURI(playlist.picture)
        playlistName.text = playlist.name
        tracksCount.text = "${playlist.tracksCount} треков"

        shareBtn.setOnClickListener {
            val liveData = playlistsViewModel.getTracksForPlaylist(playlist.id)

            val observer = object : Observer<List<Track>> {
                override fun onChanged(tracks: List<Track>) {
                    liveData.removeObserver(this)

                    if (tracks.isEmpty()) {
                        Toast.makeText(
                            requireContext(),
                            "В этом плейлисте нет списка треков, которым можно поделиться",
                            Toast.LENGTH_LONG
                        ).show()
                        findNavController().navigateUp()
                        return
                    }

                    val message = StringBuilder("${playlist.name}\n${playlist.descr}\n${tracks.size} треков")

                    for (i in tracks.indices) {
                        val track = tracks[i]
                        message.append("\n${i + 1}. ${track.artistName} - ${track.trackName} (${track.trackTime})")
                    }

                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, message.toString())
                    }

                    findNavController().navigateUp()
                    startActivity(Intent.createChooser(shareIntent, "Поделиться плейлистом"))
                }
            }

            liveData.observe(viewLifecycleOwner, observer)
        }

        editBtn.setOnClickListener {
            findNavController().navigate(R.id.action_playlistMenuDialog_to_addPlaylistFragment, bundleOf("PLAYLIST" to gson.toJson(playlist)))
        }

        deleteBtn.setOnClickListener {
            val navController = findNavController()
            val plViewModel = playlistsViewModel
            val pcViewModel = picturesViewModel
            val currentPlaylist = playlist

            navController.navigateUp()
            MaterialAlertDialogBuilder(requireActivity())
                .setTitle("Хотите удалить плейлист «${currentPlaylist.name}»?")
                .setNeutralButton("НЕТ") { dialog, which -> navController.navigateUp() }
                .setPositiveButton("ДА") { dialog, which ->
                    plViewModel.deletePlaylist(
                        Playlist(
                            currentPlaylist.id,
                            currentPlaylist.name,
                            currentPlaylist.descr,
                            currentPlaylist.tracksCount
                        )
                    )

                    pcViewModel.deletePicture((currentPlaylist.id).toString())

                    navController.navigateUp()
                }
                .show()
        }
    }
}