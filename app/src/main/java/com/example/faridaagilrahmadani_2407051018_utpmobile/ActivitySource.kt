package com.example.faridaagilrahmadani_2407051018_utpmobile

object ActivitySource {
    val dummyActivity = mutableListOf(
        Activity(
            nama = "Jogging",
            deskripsi = "Lari santai untuk meningkatkan stamina tubuh",
            durasi = 30,
            imageRes = R.drawable.jogging,
            manfaat = listOf(
                "Meningkatkan stamina",
                "Menjaga kesehatan tubuh",
                "Membakar kalori"
            ),
            kalori = 150
        ),
        Activity(
            nama = "Yoga",
            deskripsi = "Latihan fleksibilitas dan relaksasi pikiran",
            durasi = 20,
            imageRes = R.drawable.yoga,
            manfaat = listOf(
                "Meningkatkan fleksibilitas",
                "Menjaga kesehatan mental",
                "Membakar kalori"
            ),
            kalori = 100
        ),
        Activity(
            nama = "Push Up",
            deskripsi = "Latihan kekuatan otot lengan dan dada",
            durasi = 15,
            imageRes = R.drawable.pushup,
            manfaat = listOf(
                "Meningkatkan kekuatan otot",
                "Membentuk tubuh",
                "Membakar kalori"
            ),
            kalori = 75
        ),
        Activity(
            nama = "Renang",
            deskripsi = "Olahraga air yang melatih seluruh tubuh",
            durasi = 45,
            imageRes = R.drawable.renang,
            manfaat = listOf(
                "Melatih seluruh otot tubuh",
                "Meningkatkan kapasitas paru-paru",
                "Membakar kalori"
            ),
            kalori = 225
        ),
        Activity(
            nama = "Sepeda",
            deskripsi = "Bersepeda untuk meningkatkan kesehatan jantung",
            durasi = 60,
            imageRes = R.drawable.sepeda,
            manfaat = listOf(
                "Meningkatkan kesehatan jantung",
                "Melatih otot kaki",
                "Membakar kalori"
            ),
            kalori = 300
        )
    )
}