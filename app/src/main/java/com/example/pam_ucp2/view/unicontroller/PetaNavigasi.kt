package com.example.pam_ucp2.view.unicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pam_ucp2.view.HalamanDaftarBuku
import com.example.pam_ucp2.view.HalamanEntryBuku
import com.example.pam_ucp2.view.HalamanHome
import com.example.pam_ucp2.view.route.DestinasiEntryBuku
import com.example.pam_ucp2.view.route.DestinasiHome

@Composable
fun PetaNavigasi(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route
    ) {
        composable(route = DestinasiHome.route) {
            HalamanHome(
                onTambahBuku = {
                    navController.navigate(DestinasiEntryBuku.route)
                },
                onLihatDaftar = {
                    navController.navigate("daftar_buku")
                }
            )
        }

        // Layar Form Entry Buku Baru
        composable(route = DestinasiEntryBuku.route) {
            HalamanEntryBuku(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = "daftar_buku") {
            HalamanDaftarBuku(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}