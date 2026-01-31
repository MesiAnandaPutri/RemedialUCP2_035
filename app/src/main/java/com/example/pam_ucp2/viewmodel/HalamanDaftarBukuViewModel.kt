package com.example.pam_ucp2.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_ucp2.repositori.RepositoriDataBuku
import com.example.pam_ucp2.room.Book
import kotlinx.coroutines.flow.*

class HalamanDaftarBukuViewModel(repository: RepositoriDataBuku) : ViewModel() {
    val daftarBukuUiState: StateFlow<DaftarBukuUiState> = repository.getBooksByRecursiveCategory(0)
        .map { DaftarBukuUiState(listBuku = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DaftarBukuUiState()
        )
}

data class DaftarBukuUiState(val listBuku: List<Book> = listOf())
