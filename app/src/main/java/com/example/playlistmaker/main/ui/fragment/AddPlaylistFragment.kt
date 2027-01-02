package com.example.playlistmaker.main.ui.fragment

import android.content.ContentResolver
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.playlistmaker.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import androidx.activity.OnBackPressedCallback
import com.example.playlistmaker.main.data.impl.PlaylistsEntity
import com.example.playlistmaker.main.domain.models.Playlist
import com.example.playlistmaker.main.ui.common.adapter.playlists_recycler_view.PlaylistForRecyclerView
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.google.gson.Gson
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class AddPlaylistFragment : Fragment(), KoinComponent {

    private val picturesViewModel: PicturesViewModel by viewModel()

    private val playlistsViewModel: PlaylistsViewModel by viewModel()

    val gson : Gson by inject()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_add_playlist, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val header = view.findViewById<TextView>(R.id.header)
        val nameInputLayout = view.findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.nameInputLayout)
        val nameEditText = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.nameEditText)
        val descrInputLayout = view.findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.descrInputLayout)
        val descrEditText = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.descrEditText)
        val addPhotoBtn = view.findViewById<ImageButton>(R.id.add_photo_btn)
        val backBtn = view.findViewById<ImageButton>(R.id.backBtn)
        val createBtn = view.findViewById<Button>(R.id.create_playlist_btn)

        var playlist = PlaylistForRecyclerView(0, null, "", "", 0)
        if (arguments != null && !requireArguments().isEmpty) {
            playlist = gson.fromJson(arguments?.getString("PLAYLIST"), PlaylistForRecyclerView::class.java)

            header.text = "Редактировать"

            createBtn.text = "Сохранить"
            createBtn.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.blue)
            createBtn.isEnabled = true

            addPhotoBtn.setImageURI(playlist.picture)
            nameEditText.setText(playlist.name)
            descrEditText.setText(playlist.descr)
        }

        nameEditText.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                nameInputLayout.hintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextSingerColor))
            } else if(nameEditText.text.isNullOrEmpty()) {
                nameInputLayout.defaultHintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextViewActivityColor))
            } else {
                nameInputLayout.defaultHintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextSingerColor))
            }
        }

        nameEditText.doAfterTextChanged {
            if (!nameEditText.text.isNullOrEmpty()) {
                createBtn.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.blue)
                createBtn.isEnabled = true
            } else {
                createBtn.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.gray)
                createBtn.isEnabled = false
            }
        }

        descrEditText.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                descrInputLayout.hintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextSingerColor))
            } else if(nameEditText.text.isNullOrEmpty()) {
                descrInputLayout.defaultHintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextViewActivityColor))
            } else {
                descrInputLayout.defaultHintTextColor = android.content.res.ColorStateList.valueOf(com.google.android.material.color.MaterialColors.getColor(nameInputLayout, R.attr.TextSingerColor))
            }
        }

        val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            if (uri != null) {
                addPhotoBtn.scaleType = ImageView.ScaleType.FIT_XY
                addPhotoBtn?.setImageURI(uri)
                addPhotoBtn.tag = uri
            } else {
                Toast.makeText(requireContext(), "Не удалось установить фото", Toast.LENGTH_LONG).show()
            }
        }

        addPhotoBtn.setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        backBtn.setOnClickListener {
            if (nameEditText.text.isNullOrEmpty() && descrEditText.text.isNullOrEmpty() && addPhotoBtn.tag == null || createBtn.text == "Сохранить") {
                findNavController().navigateUp()
            } else {
                invokeDialog()
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (nameEditText.text.isNullOrEmpty() && descrEditText.text.isNullOrEmpty() && addPhotoBtn.tag == null || createBtn.text == "Сохранить") {
                        findNavController().navigateUp()
                    } else {
                        invokeDialog()
                    }
                }
            }
        )

        createBtn.setOnClickListener {
            if (createBtn.text == "Создать") {
                if (addPhotoBtn.tag != null) {
                    picturesViewModel.storePicture(addPhotoBtn.tag as Uri)
                } else {
                    picturesViewModel.storePicture(null)
                }

                playlistsViewModel.insertNewPlaylist(
                    Playlist(
                        0,
                        nameEditText.text.toString(),
                        descrEditText.text.toString(),
                        0
                    )
                ).observe(viewLifecycleOwner) { flag ->
                    if (flag) {
                        findNavController().navigateUp()
                    }
                }
            } else {
                picturesViewModel.replacePicture(playlist.id.toString(), addPhotoBtn.tag as Uri)
                playlistsViewModel.updatePlaylist(Playlist(playlist.id, nameEditText.text.toString(), descrEditText.text.toString(), playlist.tracksCount))

                findNavController().previousBackStackEntry?.savedStateHandle?.set("PLAYLIST", gson.toJson(PlaylistForRecyclerView(playlist.id, addPhotoBtn.tag as Uri, nameEditText.text.toString(), descrEditText.text.toString(), playlist.tracksCount)))
                findNavController().navigateUp()
            }
        }
    }

    private fun invokeDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Завершить создание плейлиста?")
            .setMessage("Все несохраненные данные будут потеряны")
            .setNeutralButton("Отмена") { dialog, which -> }
            .setPositiveButton("Завершить") { dialog, which ->
                findNavController().navigateUp()
            }
            .show()

    }
}