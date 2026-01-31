package com.example.pam_ucp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AsetDao {
    @Query("""
        SELECT a.* FROM assets a 
        INNER JOIN books b ON a.bookId = b.bookId 
        WHERE b.categoryId IN (
            WITH RECURSIVE sub_cat AS (
                SELECT categoryId FROM categories WHERE categoryId = :catId
                UNION ALL
                SELECT c.categoryId FROM categories c INNER JOIN sub_cat sc ON c.parentCategoryId = sc.categoryId
            ) SELECT categoryId FROM sub_cat
        ) AND a.status = 'Dipinjam' AND a.isDeleted = 0
    """)
    suspend fun getBorrowedAssetsByCategoryIdSync(catId: Int): List<Aset>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAset(aset: Aset)
}