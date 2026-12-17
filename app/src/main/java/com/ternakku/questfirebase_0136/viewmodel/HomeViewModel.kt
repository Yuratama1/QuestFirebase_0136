package com.ternakku.questfirebase_0136.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ternakku.questfirebase_0136.modeldata.Siswa
import com.ternakku.questfirebase_0136.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

sealed interface StatusUiSiswa {
    data class Success(
        val siswa: List<Siswa> = listOf()
    ) : StatusUiSiswa

    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}

class HomeViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var statusUiSiswa: StatusUiSiswa by mutableStateOf(
        StatusUiSiswa.Loading
    )
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            statusUiSiswa = StatusUiSiswa.Loading

            statusUiSiswa = try {
                StatusUiSiswa.Success(
                    repositorySiswa.getDataSiswa()
                )
            } catch (e: Exception) {
                StatusUiSiswa.Error
            }
        }
    }
}