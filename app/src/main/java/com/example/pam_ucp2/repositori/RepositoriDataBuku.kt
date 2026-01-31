package com.example.pam_ucp2.repositori

import com.example.pam_ucp2.room.*
import kotlinx.coroutines.flow.Flow
import java.util.Date

class RepositoriDataBuku(
    private val bookDao: BookDao,
    private val categoriesDao: CategoriesDao,
    private val asetDao: AsetDao,
    private val auditDao: AuditDao,
    private val database: PerpustakaanDatabase
) {

    fun getBooksByRecursiveCategory(categoryId: Int): Flow<List<Book>> {
        return bookDao.getBooksByCategoryRecursive(categoryId)
    }
    suspend fun deleteCategorySafety(categoryId: Int, deleteBooks: Boolean) {
        database.runInTransaction {

            val borrowedAssets = kotlinx.coroutines.runBlocking {
                asetDao.getBorrowedAssetsByCategoryIdSync(categoryId)
            }

            if (borrowedAssets.isNotEmpty()) {
                throw Exception("Gagal menghapus: Terdapat buku di kategori ini yang sedang dipinjam.")
            }

            kotlinx.coroutines.runBlocking {
                if (deleteBooks) {
                    bookDao.softDeleteBooksByCategory(categoryId)
                    auditLog("SOFT_DELETE", "books", "catId: $categoryId", "isDeleted: 1")
                } else {
                    bookDao.unlinkBooksFromCategory(categoryId)
                    auditLog("UNLINK", "books", "catId: $categoryId", "catId: NULL")
                }

                categoriesDao.softDeleteCategory(categoryId)
                auditLog("SOFT_DELETE", "categories", "id: $categoryId", "isDeleted: 1")
            }
        }
    }

    suspend fun insertCategory(category: Categories) {
        category.parentCategoryId?.let { parentId ->
            if (isCyclic(parentId, category.categoryId)) {
                throw Exception("Error: Deteksi struktur hierarki melingkar (Cyclic Reference)!")
            }
        }

        categoriesDao.insertCategory(category)
        auditLog("INSERT", "categories", "-", category.categoryName)
    }

    private suspend fun isCyclic(parentId: Int, currentId: Int): Boolean {
        var tempParentId: Int? = parentId
        while (tempParentId != null) {
            if (tempParentId == currentId) return true
            tempParentId = categoriesDao.getParentIdById(tempParentId)
        }
        return false
    }

    private suspend fun auditLog(action: String, table: String, oldVal: String, newVal: String) {
        val log = Audit(
            tableName = table,
            action = action,
            dataBefore = oldVal,
            dataAfter = newVal,
            timestamp = System.currentTimeMillis(),
            pustakawanId = "SYSTEM_ADMIN"
        )
        auditDao.insertLog(log)
    }

    suspend fun migrateData(oldDataList: List<Book>) {
        oldDataList.forEach { book ->
            bookDao.insertBook(book)
        }
    }
}