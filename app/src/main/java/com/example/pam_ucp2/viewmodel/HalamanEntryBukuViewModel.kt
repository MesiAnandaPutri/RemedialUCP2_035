package com.example.pam_ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pam_ucp2.repositori.RepositoriDataBuku
import com.example.pam_ucp2.room.Book

class HalamanEntryBukuViewModel(private val repository: RepositoriDataBuku) : ViewModel() {
    var uiState by mutableStateOf(BukuUiState())
        private set

    fun updateUiState(event: BukuEvent) {
        uiState = BukuUiState(bukuEvent = event, isEntryValid = validasiInput(event))
    }

    private fun validasiInput(event: BukuEvent): Boolean {
        return event.title.isNotBlank() && event.isbn.length >= 10 && event.categoryId != null
    }

    suspend fun saveBuku() {
        if (validasiInput(uiState.bukuEvent)) {
            repository.migrateData(listOf(uiState.bukuEvent.toBookEntity()))
        }
    }
}

data class BukuUiState(
    val bukuEvent: BukuEvent = BukuEvent(),
    val isEntryValid: Boolean = false
)

data class BukuEvent(
    val id: Int = 0,
    val isbn: String = "",
    val title: String = "",
    val categoryId: Int? = null
)

fun BukuEvent.toBookEntity(): Book = Book(
    bookId = id,
    isbn = isbn,
    title = title,
    categoryId = categoryId
)