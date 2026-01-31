package com.example.pam_ucp2.room


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assets")
data class Aset(
    @PrimaryKey
    val assetId: String,
    val bookId: Int,
    val status: String,   
    val isDeleted: Boolean = false
)