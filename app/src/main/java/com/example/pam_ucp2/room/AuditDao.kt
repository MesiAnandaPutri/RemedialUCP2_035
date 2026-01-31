package com.example.pam_ucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditDao {
    @Insert
    suspend fun insertLog(audit: Audit)

    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<Audit>>

    @Query("SELECT * FROM audit_logs WHERE tableName = :table")
    fun getLogsByTable(table: String): Flow<List<Audit>>
}