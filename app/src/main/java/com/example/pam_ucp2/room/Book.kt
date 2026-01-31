package com.example.pam_ucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val bookId: Int = 0,
    val isbn: String,
    val title: String,
    val categoryId: Int?,
    val isDeleted: Boolean = false
)