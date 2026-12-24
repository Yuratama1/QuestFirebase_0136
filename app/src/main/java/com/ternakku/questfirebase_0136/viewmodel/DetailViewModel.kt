package com.ternakku.questfirebase_0136.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ternakku.questfirebase_0136.modeldata.Siswa
import com.ternakku.questfirebase_0136.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import androidx.lifecycle.SavedStateHandle
import com.ternakku.questfirebase_0136.view.route.DestinasiDetail

sealed interface StatusDetailSiswa {
    data object Loading : StatusDetailSiswa
    data class Success(val siswa: Siswa) : StatusDetailSiswa
    data object Error : StatusDetailSiswa
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    private val idSiswa: Long =
        savedStateHandle.get<String>(DestinasiDetail.itemIdArg)?.toLong()
            ?: error("idSiswa tidak ditemukan di SavedStateHandle")

    var statusDetailSiswa: StatusDetailSiswa by mutableStateOf(
        StatusDetailSiswa.Loading
    )
        private set

    fun loadDetailSiswa(id: Long) {
        viewModelScope.launch {
            statusDetailSiswa = StatusDetailSiswa.Loading

            statusDetailSiswa = try {
                val siswa = repositorySiswa.getSatuSiswa(id)

                if (siswa != null) {
                    StatusDetailSiswa.Success(siswa)
                } else {
                    StatusDetailSiswa.Error
                }
            } catch (e: Exception) {
                StatusDetailSiswa.Error
            }
        }
    }
}