package com.example.bookmanage.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookmanage.data.local.FavoritesManager
import com.example.bookmanage.data.model.BookDetail
import com.example.bookmanage.data.repository.BookRepository
import com.example.bookmanage.data.repository.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class BookDetailUiState(
    val book: BookDetail? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isFavorite: Boolean = false
)

class BookDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BookRepository()
    private val favoritesManager = FavoritesManager(application)
    
    private val _uiState = MutableStateFlow(BookDetailUiState())
    val uiState: StateFlow<BookDetailUiState> = _uiState.asStateFlow()
    
    private var currentWorkId: String? = null
    
    fun loadBookDetails(workId: String) {
        currentWorkId = workId
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            when (val result = repository.getBookDetails(workId)) {
                is Result.Success -> {
                    _uiState.value = BookDetailUiState(
                        book = result.data,
                        isLoading = false,
                        error = null,
                        isFavorite = favoritesManager.isFavorite(workId)
                    )
                }
                is Result.Error -> {
                    _uiState.value = BookDetailUiState(
                        book = null,
                        isLoading = false,
                        error = result.message,
                        isFavorite = false
                    )
                }
            }
        }
    }
    
    fun toggleFavorite() {
        currentWorkId?.let { workId ->
            if (_uiState.value.isFavorite) {
                favoritesManager.removeFavorite(workId)
            } else {
                favoritesManager.addFavorite(workId)
            }
            _uiState.value = _uiState.value.copy(
                isFavorite = !_uiState.value.isFavorite
            )
        }
    }
}
