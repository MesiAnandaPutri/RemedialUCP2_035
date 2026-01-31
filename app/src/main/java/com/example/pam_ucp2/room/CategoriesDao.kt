package com.example.pam_ucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriesDao {
    @Insert
    suspend fun insertCategory(categories: Categories)

    @Update
    suspend fun updateCategory(categories: Categories)

    @Query("""
        WITH RECURSIVE sub_categories AS (
            SELECT * FROM categories WHERE categoryId = :parentId
            UNION ALL
            SELECT c.* FROM categories c 
            INNER JOIN sub_categories sc ON c.parentCategoryId = sc.categoryId
        )
        SELECT * FROM sub_categories WHERE isDeleted = 0
    """)
    fun getCategoryHierarchy(parentId: Int): Flow<List<Categories>>

    @Query("SELECT * FROM categories WHERE isDeleted = 0")
    fun getAllCategories(): Flow<List<Categories>>
}