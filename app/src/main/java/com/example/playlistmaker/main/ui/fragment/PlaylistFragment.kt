package com.example.playlistmaker.main.ui.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.playlistmaker.R
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistsAdapter
import com.example.playlistmaker.main.ui.common.type_adapters.UriTypeAdapter
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.player.ui.activity.AudioPlayerFragment
import com.example.playlistmaker.search.domain.models.Track
import com.example.playlistmaker.search.ui.common.adapter.track_adapter.TrackAdapter
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.gson.Gson
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToLong

class PlaylistFragment : Fragment(), KoinComponent {
    val playlistsViewModel: PlaylistsViewModel by viewModel()
    val gson : Gson by inject()
    private lateinit var playlist: PlaylistForRecyclerView
    private lateinit var recyclerView: RecyclerView
    private lateinit var info: TextView
    private lateinit var noTracksTextView: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_playlist, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val backBtn = view.findViewById<ImageButton>(R.id.backBtn)
        val playlistPic = view.findViewById<ImageView>(R.id.playlistPic)
        recyclerView = view.findViewById(R.id.songsInPlaylistRecyclerView)
        val name = view.findViewById<TextView>(R.id.playlistName)
        val descr = view.findViewById<TextView>(R.id.playlistDescr)
        info = view.findViewById(R.id.addInfo)
        val shareBtn = view.findViewById<ImageButton>(R.id.shareButton)
        val menuBtn = view.findViewById<ImageButton>(R.id.menu)
        noTracksTextView = view.findViewById(R.id.noTracksTextView)
        val bottomSheet = view.findViewById<LinearLayout>(R.id.bottom_sheet)
        val behavior = BottomSheetBehavior.from(bottomSheet)

        val topMarginPx = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP, 550f, resources.displayMetrics
        ).toInt()

        view.post {
            val parentHeight = (bottomSheet.parent as View).height
            val sheetHeight = parentHeight - topMarginPx

            behavior.peekHeight = sheetHeight
            behavior.isHideable = false
            behavior.state = BottomSheetBehavior.STATE_COLLAPSED
        }

        playlist = gson.fromJson(arguments?.getString("PLAYLIST"), PlaylistForRecyclerView::class.java)

        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle
        savedStateHandle?.getLiveData<String>("PLAYLIST")?.observe(viewLifecycleOwner) { result ->
            playlist = gson.fromJson(result, PlaylistForRecyclerView::class.java)

            playlistPic.setImageURI(playlist.picture)
            name.text = playlist.name
            descr.text = playlist.descr

            savedStateHandle.remove<String>("PLAYLIST")
        }

        name.text = playlist.name

        if (!playlist.descr.isNullOrEmpty()) {
            descr.text = playlist.descr
        }

        if (playlist.picture != null) {
            playlistPic.setImageURI(playlist.picture)
        }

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

                    startActivity(Intent.createChooser(shareIntent, "Поделиться плейлистом"))
                }
            }

            liveData.observe(viewLifecycleOwner, observer)
        }

        menuBtn.setOnClickListener { findNavController().navigate(R.id.action_playlistFragment_to_playlistMenuDialog, bundleOf("PLAYLIST" to gson.toJson(playlist))) }

        backBtn.setOnClickListener { findNavController().navigateUp() }
    }

    override fun onResume() {
        super.onResume()
        setup()
    }

    private fun setup() {
        playlistsViewModel.getTracksForPlaylist(playlist.id).observe(viewLifecycleOwner) { tracks ->
            val formatter = SimpleDateFormat("mm:ss", Locale.getDefault()).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            var length = formatter.parse("00:00")?.time ?: 0L
            for (track in tracks) {
                length += formatter.parse(track.trackTime)?.time ?: 0L
            }

            info.text = "${(length / 60_000.0).roundToLong()} минут \u00B7 ${tracks.size} треков"

            if (tracks.isNullOrEmpty()) {
                noTracksTextView.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                noTracksTextView.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE

                recyclerView.adapter = TrackAdapter(
                    tracks,
                    onItemClick = { clickedTrack ->
                        val jsonString = gson.toJson(clickedTrack)

                        findNavController().navigate(
                            R.id.action_playlistFragment_to_audioPlayerFragment,
                            AudioPlayerFragment.createArgs(jsonString)
                        )
                    },
                    onItemLongClick = { clickedTrack ->
                        MaterialAlertDialogBuilder(requireContext())
                            .setTitle("Хотите удалить трек?")
                            .setNeutralButton("НЕТ") { dialog, which -> }
                            .setPositiveButton("ДА") { dialog, which ->
                                playlistsViewModel.deleteTrackFromPlaylistTable(
                                    playlist.id,
                                    clickedTrack.trackId
                                )
                            }
                            .show()
                    })
            }
        }
    }
}