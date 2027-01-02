package com.example.playlistmaker.main.di

import android.net.Uri
import com.example.playlistmaker.main.data.impl.SearchHistoryRepositoryImpl
import com.example.playlistmaker.main.domain.api.interactors.SearchHistoryInteractor
import com.example.playlistmaker.main.domain.api.repositories.SearchHistoryRepository
import com.example.playlistmaker.main.domain.impl.SearchHistoryInteractorImpl
import org.koin.dsl.bind
import org.koin.dsl.module
import androidx.room.Room
import com.example.playlistmaker.main.data.PicturesClient
import com.example.playlistmaker.main.data.PlaylistsClient
import com.example.playlistmaker.main.data.TracksClient
import com.example.playlistmaker.main.data.impl.PicturesClientImpl
import com.example.playlistmaker.main.data.impl.PicturesRepositoryImpl
import com.example.playlistmaker.main.data.impl.PlaylistsClientImpl
import com.example.playlistmaker.main.data.impl.PlaylistsDatabase
import com.example.playlistmaker.main.data.impl.PlaylistsRepositoryImpl
import com.example.playlistmaker.main.data.impl.TrackDatabase
import com.example.playlistmaker.main.data.impl.TracksClientImpl
import com.example.playlistmaker.main.data.impl.TracksRepositoryImpl
import com.example.playlistmaker.main.domain.api.interactors.PicturesInteractor
import com.example.playlistmaker.main.domain.api.interactors.PlaylistsInteractor
import com.example.playlistmaker.main.domain.api.interactors.TracksInteractor
import com.example.playlistmaker.main.domain.api.repositories.PicturesRepository
import com.example.playlistmaker.main.domain.api.repositories.PlaylistsRepository
import com.example.playlistmaker.main.domain.api.repositories.TracksRepository
import com.example.playlistmaker.main.domain.impl.PicturesInteractorImpl
import com.example.playlistmaker.main.domain.impl.PlaylistsInteractorImpl
import com.example.playlistmaker.main.domain.impl.TracksInteractorImpl
import com.example.playlistmaker.main.ui.common.type_adapters.UriTypeAdapter
import com.example.playlistmaker.main.ui.view_model.FavouritesViewModel
import com.example.playlistmaker.main.ui.view_model.HistoryViewModel
import com.example.playlistmaker.main.ui.view_model.PicturesViewModel
import com.example.playlistmaker.main.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.search.domain.models.Track
import com.example.playlistmaker.settings.data.StorageClient
import com.example.playlistmaker.settings.data.storage.PrefsStorageClient
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.qualifier.named

val mainModule = module {
    factory {
        SearchHistoryInteractorImpl(get())
    } bind SearchHistoryInteractor::class

    factory {
        SearchHistoryRepositoryImpl(get<PrefsStorageClient<MutableList<Track>>>(named("searchHistoryStorage")))
    } bind SearchHistoryRepository::class

    viewModel {
        HistoryViewModel(get())
    }

    viewModel {
        FavouritesViewModel(get())
    }

    viewModel {
        PicturesViewModel(get())
    }

    viewModel {
        PlaylistsViewModel(get())
    }

    factory (named("searchHistoryStorage")) {
        PrefsStorageClient<MutableList<Track>>("search_history", androidContext(), "search_history", object : TypeToken<MutableList<Track>>() {}.type, get())
    } bind StorageClient::class

    single {
        Room.databaseBuilder(androidContext(), TrackDatabase::class.java, "database.db").build()
    }

    single {
        Room.databaseBuilder(androidContext(), PlaylistsDatabase::class.java, "database1.db").build()
    }

    factory {
        TracksClientImpl(get())
    } bind TracksClient::class

    factory {
        TracksRepositoryImpl(get())
    } bind TracksRepository::class

    factory {
        TracksInteractorImpl(get())
    } bind TracksInteractor::class

    factory {
        PlaylistsClientImpl(get())
    } bind PlaylistsClient::class

    factory {
        PlaylistsRepositoryImpl(get())
    } bind PlaylistsRepository::class

    factory {
        PlaylistsInteractorImpl(get())
    } bind PlaylistsInteractor::class

    factory {
        PicturesClientImpl(androidContext())
    } bind PicturesClient::class

    factory {
        PicturesRepositoryImpl(get())
    } bind PicturesRepository::class

    factory {
        PicturesInteractorImpl(get())
    } bind PicturesInteractor::class

    factory {
        GsonBuilder()
            .registerTypeAdapter(Uri::class.java, UriTypeAdapter())
            .create()
    }
}