package com.example.pertemuan14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan14.modeldata.DetailSiswa
import com.example.pertemuan14.modeldata.toDetailSiswa
import com.example.pertemuan14.repositori.RepositorySiswa
import com.example.pertemuan14.view.route.DestinasiDetail
import kotlinx.coroutines.launch

data class ItemDetailsUiState(
    val outideDetails: Boolean = false,
    val detailSiswa: DetailSiswa = DetailSiswa()
)

class DetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val itemId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var uiState by mutableStateOf(ItemDetailsUiState())
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            uiState = ItemDetailsUiState(outideDetails = true)
            val siswa = repositorySiswa.getSatuSiswa(itemId)
            if (siswa != null) {
                uiState = ItemDetailsUiState(
                    outideDetails = false,
                    detailSiswa = siswa.toDetailSiswa()
                )
            }
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.hapusSatuSiswa(itemId)
    }
}
