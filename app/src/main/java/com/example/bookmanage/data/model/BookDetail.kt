package com.example.bookmanage.data.model

import com.google.gson.annotations.SerializedName

data class BookDetail(
    @SerializedName("key")
    val key: String,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("authors")
    val authors: List<AuthorRef>? = null,
    
    @SerializedName("covers")
    val covers: List<Int>? = null,
    
    @SerializedName("description")
    val description: Any? = null, // Can be String or object with "value" field
    
    @SerializedName("number_of_pages")
    val numberOfPages: Int? = null,
    
    @SerializedName("first_publish_date")
    val firstPublishDate: String? = null
) {
    data class AuthorRef(
        @SerializedName("author")
        val author: AuthorKey
    ) {
        data class AuthorKey(
            @SerializedName("key")
            val key: String
        )
    }
    
    fun getWorkId(): String {
        return key.removePrefix("/works/")
    }
    
    fun getCoverUrl(size: String = "L"): String? {
        return covers?.firstOrNull()?.let {
            "https://covers.openlibrary.org/b/id/$it-$size.jpg"
        }
    }
    
    fun getDescription(): String {
        return when (description) {
            is String -> description
            is Map<*, *> -> (description as? Map<String, Any>)?.get("value") as? String ?: "No description available"
            else -> "No description available"
        }
    }
    
    fun getYear(): String {
        return firstPublishDate ?: "Unknown"
    }
}
