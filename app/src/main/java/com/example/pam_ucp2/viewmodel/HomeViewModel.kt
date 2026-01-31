package com.example.pam_ucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_ucp2.repositori.RepositoriDataBuku
import com.example.pam_ucp2.room.Book
import com.example.pam_ucp2.room.Categories
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: RepositoriDataBuku) : ViewModel() {

    private val _selectedCategoryId = MutableStateFlow<Int?>(null)

    val homeUiState: StateFlow<HomeUiState> = _selectedCategoryId
        .flatMapLatest { id ->
            if (id == null) repository.getBooksByRecursiveCategory(0) // Default all or root
            else repository.getBooksByRecursiveCategory(id)
        }
        .map { HomeUiState(listBuku = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = HomeUiState()
        )

    fun deleteCategory(catId: Int) {
        viewModelScope.launch {
            try {
                repository.deleteCategorySafety(catId, deleteBooks = false)
            } catch (e: Exception) {
                // Logika error handling bisa dikirim ke UI
            }
        }
    }

    fun runMigration(oldBooks: List<Book>) {
        viewModelScope.launch {
            repository.migrateData(oldBooks)
        }
    }
}

data class HomeUiState(
    val listBuku: List<Book> = listOf(),
    val isLoading: Boolean = false
)