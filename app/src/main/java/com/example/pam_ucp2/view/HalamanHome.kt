package com.example.pam_ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_ucp2.room.Book
import com.example.pam_ucp2.viewmodel.HomeViewModel
import com.example.pam_ucp2.viewmodel.provider.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHome(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val homeUiState by viewModel.homeUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Manajemen Buku Perpustakaan") })
        }
    ) { innerPadding ->
        Column(modifier = modifier.padding(innerPadding)) {
            if (homeUiState.listBuku.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("Tidak ada buku dalam kategori ini.")
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(homeUiState.listBuku) { buku ->
                        CardBuku(buku = buku)
                    }
                }
            }
        }
    }
}

@Composable
fun CardBuku(buku: Book) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = buku.title, style = MaterialTheme.typography.titleLarge)
            Text(text = "ISBN: ${buku.isbn}", style = MaterialTheme.typography.bodyMedium)
            Text(
                text = "ID Kategori: ${buku.categoryId ?: "Tanpa Kategori"}",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}