package com.example.pam_ucp2.room


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class Categories(
    @PrimaryKey(autoGenerate = true)
    val categoryId: Int = 0,
    val categoryName: String,
    val parentCategoryId: Int? = null,
    val isDeleted: Boolean = false
)
