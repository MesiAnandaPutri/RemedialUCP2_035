package com.example.pam_ucp2.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        Book::class,
        Authors::class,
        Categories::class,
        Aset::class,
        Audit::class,
        BookAuthorCrossRef::class
    ],
    version = 1,
    exportSchema = false
)
abstract class PerpustakaanDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
    abstract fun authorsDao(): AuthorsDao
    abstract fun categoriesDao(): CategoriesDao
    abstract fun asetDao(): AsetDao
    abstract fun auditDao(): AuditDao

    companion object {
        @Volatile
        private var Instance: PerpustakaanDatabase? = null

        fun getDatabase(context: Context): PerpustakaanDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    PerpustakaanDatabase::class.java,
                    "perpustakaan_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}