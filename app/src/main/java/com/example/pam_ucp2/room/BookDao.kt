package com.example.pam_ucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert
    suspend fun insertBook(book: Book)

    @Query("""
        WITH RECURSIVE sub_cat AS (
            SELECT categoryId FROM categories WHERE categoryId = :parentId
            UNION ALL
            SELECT c.categoryId FROM categories c INNER JOIN sub_cat sc ON c.parentCategoryId = sc.categoryId
        )
        SELECT * FROM books WHERE categoryId IN sub_cat AND isDeleted = 0
    """)
    fun getBooksByCategoryRecursive(parentId: Int): Flow<List<Book>>

    @Update
    suspend fun updateBook(book: Book)

    @Delete
    suspend fun deleteBook(book: Book)
}