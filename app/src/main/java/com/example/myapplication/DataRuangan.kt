package com.example.myapplication

object DataRuangan {
    val listRuangan = listOf(
        Ruangan(1, "Ruang Kelas A101", "40 orang", "AC • Proyektor • WiFi", "Tersedia", "🏫"),
        Ruangan(2, "Ruang Kelas B202", "35 orang", "AC • Proyektor • Whiteboard", "Tersedia", "🏫"),
        Ruangan(3, "Lab Komputer 1", "30 orang", "AC • 30 PC • WiFi • Proyektor", "Dipinjam", "💻"),
        Ruangan(4, "Aula Utama", "200 orang", "AC • Panggung • Sound System", "Tersedia", "🎭"),
        Ruangan(5, "Ruang Seminar", "80 orang", "AC • Proyektor • Mic • Sound", "Tersedia", "🎤"),
        Ruangan(6, "Lab Komputer 2", "25 orang", "AC • 25 PC • WiFi", "Dipinjam", "💻"),
        Ruangan(7, "Ruang Rapat Dosen", "20 orang", "AC • TV • Whiteboard", "Tersedia", "📊"),
        Ruangan(8, "Ruang Diskusi C301", "15 orang", "AC • Whiteboard • WiFi", "Tersedia", "💬")
    )

    fun getRuanganTersedia() = listRuangan.filter { it.status == "Tersedia" }
}
