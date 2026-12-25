package com.ternakku.questfirebase_0136.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ternakku.questfirebase_0136.modeldata.DetailSiswa
import com.ternakku.questfirebase_0136.modeldata.UIStateSiswa
import com.ternakku.questfirebase_0136.modeldata.toDataSiswa
import com.ternakku.questfirebase_0136.repositori.RepositorySiswa

class EntryViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isSaving by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    private fun validasiInput(
        uiState: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(uiState) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )

        errorMessage = null
    }

    suspend fun addSiswa(): Boolean {
        if (!validasiInput()) {
            errorMessage = "Semua kolom wajib diisi."
            return false
        }

        isSaving = true
        errorMessage = null

        return try {
            repositorySiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
            true
        } catch (e: Exception) {
            e.printStackTrace()
            errorMessage = e.message
                ?: "Gagal menyimpan data siswa ke Firebase."
            false
        } finally {
            isSaving = false
        }
    }
}