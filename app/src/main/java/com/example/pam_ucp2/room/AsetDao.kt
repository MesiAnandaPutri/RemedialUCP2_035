package com.example.pam_ucp2.room


import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AsetDao {
    @Insert
    suspend fun insertAsset(aset: Aset)

    @Update
    suspend fun updateAsset(aset: Aset)

    @Query("SELECT * FROM assets WHERE bookId = :bookId AND status = 'Dipinjam' AND isDeleted = 0")
    suspend fun getBorrowedAssetsByBook(bookId: Int): List<Aset>

    @Transaction
    suspend fun safeDeleteAsset(aset: Aset) {
        if (aset.status == "Dipinjam") {
            throw Exception("Rollback: Aset sedang dipinjam")
        }
        updateAsset(aset.copy(isDeleted = true))
    }
}