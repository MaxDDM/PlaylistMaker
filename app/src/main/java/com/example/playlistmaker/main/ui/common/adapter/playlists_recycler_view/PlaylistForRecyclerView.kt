package com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view

import android.net.Uri

data class PlaylistForRecyclerView(val id: Int, val picture: Uri?, val name: String, val descr: String, val tracksCount: Int)