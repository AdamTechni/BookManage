package com.example.bookmanage.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookmanage.data.model.Book
import com.example.bookmanage.data.model.BookDetail
import com.example.bookmanage.ui.components.BookCard
import com.example.bookmanage.ui.components.EmptyState
import com.example.bookmanage.ui.components.LoadingIndicator
import com.example.bookmanage.ui.viewmodel.FavoritesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onBookClick: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: FavoritesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Favorites") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when {
                uiState.isLoading -> {
                    LoadingIndicator()
                }
                uiState.favoriteBooks.isEmpty() -> {
                    EmptyState(message = "No favorite books yet.\nAdd some from the home screen!")
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.favoriteBooks) { bookDetail ->
                            // Convert BookDetail to Book for BookCard
                            val book = bookDetailToBook(bookDetail)
                            BookCard(
                                book = book,
                                onClick = { onBookClick(bookDetail.getWorkId()) }
                            )
                        }
                    }
                }
            }
        }
    }
}

// Helper function to convert BookDetail to Book for display
private fun bookDetailToBook(bookDetail: BookDetail): Book {
    return Book(
        key = bookDetail.key,
        title = bookDetail.title,
        authors = bookDetail.authors?.map { 
            Book.Author(name = it.author.key.split("/").last()) 
        },
        coverId = bookDetail.covers?.firstOrNull()
    )
}
