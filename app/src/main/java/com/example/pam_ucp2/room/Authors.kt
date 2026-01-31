package com.example.pam_ucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "authors")
data class Authors(
    @PrimaryKey(autoGenerate = true)
    val authorId: Int = 0,
    val authorName: String,
    val bio: String
)

@Entity(tableName = "book_author_pivot", primaryKeys = ["bookId", "authorId"])
data class BookAuthorCrossRef(
    val bookId: Int,
    val authorId: Int
)