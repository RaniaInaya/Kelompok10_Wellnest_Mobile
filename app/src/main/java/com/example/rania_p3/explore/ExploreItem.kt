package com.example.rania_p3.explore

// MATERI BARU 6: seperti ProductModel di ZIP praktikum.
// Gambar memakai resource lokal agar semua item muncul tanpa internet.
data class ExploreItem(
    val name: String,
    val info: String,
    val description: String,
    val imageRes: Int,
    val emoji: String,
    val type: String
)
