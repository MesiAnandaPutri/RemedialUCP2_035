package com.example.pam_ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_ucp2.viewmodel.BukuEvent
import com.example.pam_ucp2.viewmodel.HalamanEntryBukuViewModel
import com.example.pam_ucp2.viewmodel.provider.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEntryBuku(
    onNavigateBack: () -> Unit,
    viewModel: HalamanEntryBukuViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    Scaffold(
        topBar = { TopAppBar(title = { Text("Entry Buku") }) }
    ) { innerPadding ->
        EntryBody(
            bukuUiState = viewModel.uiState,
            onValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.saveBuku()
                    onNavigateBack()
                }
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun EntryBody(
    bukuUiState: com.example.pam_ucp2.viewmodel.BukuUiState,
    onValueChange: (BukuEvent) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        OutlinedTextField(
            value = bukuUiState.bukuEvent.title,
            onValueChange = { onValueChange(bukuUiState.bukuEvent.copy(title = it)) },
            label = { Text("Judul Buku") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = bukuUiState.bukuEvent.isbn,
            onValueChange = { onValueChange(bukuUiState.bukuEvent.copy(isbn = it)) },
            label = { Text("ISBN") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onSaveClick,
            enabled = bukuUiState.isEntryValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan Buku")
        }
    }
}