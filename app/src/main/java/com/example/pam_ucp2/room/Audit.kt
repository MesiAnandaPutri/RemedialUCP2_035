package com.example.pam_ucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_logs")
data class Audit(
    @PrimaryKey(autoGenerate = true)
    val logId: Int = 0,
    val tableName: String,
    val action: String,
    val dataBefore: String,
    val dataAfter: String,
    val timestamp: Long = System.currentTimeMillis(),
    val pustakawanId: String
)