package com.example.pertemuan14.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pertemuan14.repositori.AplikasiDataSiswa
import androidx.lifecycle.createSavedStateHandle

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa = (
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataSiswa
)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EntryViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { DetailsViewModel(createSavedStateHandle(), aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EditViewModel(createSavedStateHandle(), aplikasiDataSiswa().container.repositorySiswa) }
    }
}