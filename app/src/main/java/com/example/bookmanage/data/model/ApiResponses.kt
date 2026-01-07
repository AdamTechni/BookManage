package com.example.bookmanage.data.model

import com.google.gson.annotations.SerializedName

data class SubjectsResponse(
    @SerializedName("works")
    val works: List<Book>
)
