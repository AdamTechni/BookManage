package com.example.bookmanage.data.model

import com.google.gson.annotations.SerializedName

data class Book(
    @SerializedName("key")
    val key: String,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("authors")
    val authors: List<Author>? = null,
    
    @SerializedName("cover_id")
    val coverId: Int? = null
) {
    data class Author(
        @SerializedName("name")
        val name: String
    )
    
    fun getWorkId(): String {
        return key.removePrefix("/works/")
    }
    
    fun getCoverUrl(size: String = "M"): String? {
        return coverId?.let {
            "https://covers.openlibrary.org/b/id/$it-$size.jpg"
        }
    }
    
    fun getAuthorsString(): String {
        return authors?.joinToString(", ") { it.name } ?: "Unknown Author"
    }
}
