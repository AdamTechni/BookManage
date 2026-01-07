package com.example.bookmanage.data.network

import com.example.bookmanage.data.model.BookDetail
import com.example.bookmanage.data.model.SubjectsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface OpenLibraryApi {
    
    @GET("subjects/fiction.json")
    suspend fun getSubjectBooks(
        @Query("limit") limit: Int = 20
    ): SubjectsResponse
    
    @GET("works/{id}.json")
    suspend fun getWorkDetails(
        @Path("id") workId: String
    ): BookDetail
}
