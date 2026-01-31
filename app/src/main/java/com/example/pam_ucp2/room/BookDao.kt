package com.example.pam_ucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: Book): Long

    @Query("""
        WITH RECURSIVE sub_cat AS (
            SELECT categoryId FROM categories WHERE categoryId = :parentId
            UNION ALL
            SELECT c.categoryId FROM categories c INNER JOIN sub_cat sc ON c.parentCategoryId = sc.categoryId
        )
        SELECT * FROM books WHERE categoryId IN sub_cat AND isDeleted = 0
    """)
    fun getBooksByCategoryRecursive(parentId: Int): Flow<List<Book>>

    @Query("UPDATE books SET isDeleted = 1 WHERE categoryId = :catId")
    suspend fun softDeleteBooksByCategory(catId: Int)

    @Query("UPDATE books SET categoryId = NULL WHERE categoryId = :catId")
    suspend fun unlinkBooksFromCategory(catId: Int)

    @Query("SELECT * FROM books WHERE isDeleted = 0")
    fun getAllBooks(): Flow<List<Book>>
}