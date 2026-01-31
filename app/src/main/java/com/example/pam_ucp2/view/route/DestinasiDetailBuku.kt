package com.example.pam_ucp2.view.route


object DestinasiDetailBuku : DestinasiNavigasi {
    override val route = "detail_buku"
    override val titleRes = "Detail Buku"
    const val BUKU_ID = "bukuId"
    val routeWithArgs = "$route/{$BUKU_ID}"
}