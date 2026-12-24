package com.ternakku.questfirebase_0136.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ternakku.questfirebase_0136.viewmodel.DetailViewModel
import com.ternakku.questfirebase_0136.viewmodel.PenyediaViewModel
import com.ternakku.questfirebase_0136.viewmodel.StatusUIDetail

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    id: Long,
    navigateBack: () -> Unit,
    navigateToEdit: (Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = "Detail Siswa",
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        },
        modifier = modifier
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (val status = viewModel.statusUIDetail) {

                is StatusUIDetail.Loading -> {
                    CircularProgressIndicator()
                }

                is StatusUIDetail.Error -> {
                    Text(
                        text = "Data siswa tidak ditemukan.",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Button(onClick = navigateBack) {
                        Text("Kembali")
                    }
                }

                is StatusUIDetail.Success -> {
                    val siswa = status.satuSiswa

                    if (siswa != null) {
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Informasi Siswa",
                                    style = MaterialTheme.typography.titleLarge
                                )

                                Text(text = "Nama: ${siswa.nama}")
                                Text(text = "Alamat: ${siswa.alamat}")
                                Text(text = "Nomor Telepon: ${siswa.telpon}")
                            }
                        }

                        Button(
                            onClick = {
                                navigateToEdit(siswa.id)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp)
                        ) {
                            Text("Edit Data Siswa")
                        }
                    } else {
                        Text(
                            text = "Data siswa tidak ditemukan.",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Button(onClick = navigateBack) {
                            Text("Kembali")
                        }
                    }
                }
            }
        }
    }
}