package com.readymon.bookstore.model

data class Book(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val description: String = "",
    val year: Int = 0,
    val genre: String = ""
) {
    constructor() : this("", "", "", "", 0, "")

    fun toMap(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "title" to title,
            "author" to author,
            "description" to description,
            "year" to year,
            "genre" to genre
        )
    }
}