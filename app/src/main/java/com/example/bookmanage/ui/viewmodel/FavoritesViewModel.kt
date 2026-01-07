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

data class FavoritesUiState(
    val favoriteBooks: List<BookDetail> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BookRepository()
    private val favoritesManager = FavoritesManager(application)
    
    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()
    
    init {
        loadFavorites()
    }
    
    fun loadFavorites() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            val favoriteIds = favoritesManager.getFavorites()
            
            if (favoriteIds.isEmpty()) {
                _uiState.value = FavoritesUiState(
                    favoriteBooks = emptyList(),
                    isLoading = false,
                    error = null
                )
                return@launch
            }
            
            val books = mutableListOf<BookDetail>()
            var hasError = false
            
            for (id in favoriteIds) {
                when (val result = repository.getBookDetails(id)) {
                    is Result.Success -> books.add(result.data)
                    is Result.Error -> hasError = true
                }
            }
            
            _uiState.value = FavoritesUiState(
                favoriteBooks = books,
                isLoading = false,
                error = if (hasError) "Some books could not be loaded" else null
            )
        }
    }
    
    fun removeFavorite(workId: String) {
        favoritesManager.removeFavorite(workId)
        loadFavorites()
    }
}
