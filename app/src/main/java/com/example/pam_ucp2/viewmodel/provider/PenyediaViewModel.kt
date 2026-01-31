package com.example.pam_ucp2.viewmodel.provider

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pam_ucp2.repositori.AppContainer
import com.example.pam_ucp2.repositori.PelayanAppContainer
import com.example.pam_ucp2.viewmodel.HalamanDaftarBukuViewModel
import com.example.pam_ucp2.viewmodel.HalamanEntryBukuViewModel
import com.example.pam_ucp2.viewmodel.HomeViewModel

class PerpustakaanApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = PelayanAppContainer(this)
    }
}

object PenyediaViewModel {val Factory = viewModelFactory {
    initializer { HomeViewModel(perpustakaanApp().container.repositoriDataBuku) }
    initializer { HalamanEntryBukuViewModel(perpustakaanApp().container.repositoriDataBuku) }
    initializer { HalamanDaftarBukuViewModel(perpustakaanApp().container.repositoriDataBuku) }
}
}

fun CreationExtras.perpustakaanApp(): PerpustakaanApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PerpustakaanApplication)