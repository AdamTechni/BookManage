package com.example.bookmanage.data.repository

import com.example.bookmanage.data.model.Book
import com.example.bookmanage.data.model.BookDetail
import com.example.bookmanage.data.network.RetrofitInstance

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
}

class BookRepository {
    private val api = RetrofitInstance.api
    
    suspend fun getBooks(): Result<List<Book>> {
        return try {
            val response = api.getSubjectBooks(limit = 20)
            Result.Success(response.works)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error occurred")
        }
    }
    
    suspend fun getBookDetails(workId: String): Result<BookDetail> {
        return try {
            val response = api.getWorkDetails(workId)
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error occurred")
        }
    }
}
