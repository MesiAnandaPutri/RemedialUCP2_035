package com.example.pam_ucp2.room


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AuthorsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAuthor(authors: Authors)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookAuthor(crossRef: BookAuthorCrossRef)

    @Query("SELECT * FROM authors")
    fun getAllAuthors(): Flow<List<Authors>>
}