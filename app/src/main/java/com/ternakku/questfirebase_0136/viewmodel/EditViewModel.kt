package com.ternakku.questfirebase_0136.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ternakku.questfirebase_0136.modeldata.DetailSiswa
import com.ternakku.questfirebase_0136.modeldata.UIStateSiswa
import com.ternakku.questfirebase_0136.modeldata.toDataSiswa
import com.ternakku.questfirebase_0136.modeldata.toDetailSiswa
import com.ternakku.questfirebase_0136.modeldata.toUiStateSiswa
import com.ternakku.questfirebase_0136.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import androidx.lifecycle.SavedStateHandle
import com.ternakku.questfirebase_0136.view.route.DestinasiDetail

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var isSaved by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    private var siswaId: Long =
        savedStateHandle.get<String>(DestinasiDetail.itemIdArg)?.toLong()
            ?: error("idSiswa tidak ditemukan di SavedStateHandle")

    private fun validasiInput(
        detailSiswa: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(detailSiswa) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    fun loadSiswa(id: Long) {
        siswaId = id

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val siswa = repositorySiswa.getSatuSiswa(id)

                if (siswa != null) {
                    uiStateSiswa = siswa.toUiStateSiswa(
                        isEntryValid = validasiInput(
                            siswa.toDetailSiswa()
                        )
                    )
                } else {
                    errorMessage = "Data siswa tidak ditemukan"
                }
            } catch (e: Exception) {
                errorMessage = e.message
                    ?: "Gagal mengambil data siswa"
            } finally {
                isLoading = false
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    fun editSiswa() {
        if (!validasiInput()) return

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                repositorySiswa.editSatuSiswa(
                    id = siswaId,
                    siswa = uiStateSiswa.detailSiswa.toDataSiswa()
                )

                isSaved = true
            } catch (e: Exception) {
                errorMessage = e.message
                    ?: "Gagal mengubah data siswa"
            } finally {
                isLoading = false
            }
        }
    }
}