package com.example.faridaagilrahmadani_2407051018_utpmobile

import androidx.annotation.DrawableRes

data class Activity(
    val nama: String,
    val deskripsi: String,
    val durasi: Int,
    @DrawableRes val imageRes: Int,
    val manfaat: List<String> = listOf(
        "Meningkatkan stamina",
        "Menjaga kesehatan tubuh",
        "Membakar kalori"
    ),
    val kalori: Int = durasi * 5
)