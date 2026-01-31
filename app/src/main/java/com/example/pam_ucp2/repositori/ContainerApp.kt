package com.example.pam_ucp2.repositori

import android.content.Context
import com.example.pam_ucp2.room.PerpustakaanDatabase

interface AppContainer {
    val repositoriDataBuku: RepositoriDataBuku
}

class PelayanAppContainer(private val context: Context) : AppContainer {
    private val database: PerpustakaanDatabase by lazy {
        PerpustakaanDatabase.getDatabase(context)
    }

    override val repositoriDataBuku: RepositoriDataBuku by lazy {
        RepositoriDataBuku(
            bookDao = database.bookDao(),
            categoriesDao = database.categoriesDao(),
            asetDao = database.asetDao(),
            auditDao = database.auditDao(),
            database = database
        )
    }
}