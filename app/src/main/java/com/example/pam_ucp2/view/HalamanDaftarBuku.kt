package com.example.pam_ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_ucp2.viewmodel.HalamanDaftarBukuViewModel
import com.example.pam_ucp2.viewmodel.provider.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDaftarBuku(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HalamanDaftarBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    // Mengambil state dari ViewModel menggunakan Flow collectAsState
    val uiState by viewModel.daftarBukuUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Seluruh Koleksi Buku") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (uiState.listBuku.isEmpty()) {
                // Menampilkan pesan jika data kosong (Asynchronous Empty State)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Belum ada buku tersedia.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                // List responsif menggunakan container LazyColumn
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(uiState.listBuku) { buku ->
                        CardBuku(buku = buku)
                    }
                }
            }
        }
    }
}