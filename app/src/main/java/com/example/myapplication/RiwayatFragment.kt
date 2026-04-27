package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RiwayatFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_riwayat, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dummyRiwayat = listOf(
            Riwayat(1, "Ruang Seminar", "Senin, 21 April 2026 | 09.00 – 12.00", "Seminar Tugas Akhir", "Aktif"),
            Riwayat(2, "Aula Utama", "Jumat, 18 April 2026 | 13.00 – 16.00", "Acara BEM Universitas", "Selesai"),
            Riwayat(3, "Lab Komputer 1", "Rabu, 16 April 2026 | 10.00 – 12.00", "Praktikum Pemrograman Mobile", "Selesai"),
            Riwayat(4, "Ruang Kelas A101", "Senin, 14 April 2026 | 08.00 – 10.00", "Presentasi Kelompok SI", "Selesai"),
            Riwayat(5, "Ruang Diskusi C301", "Kamis, 10 April 2026 | 14.00 – 16.00", "Diskusi Penelitian", "Dibatalkan")
        )

        val rv = view.findViewById<RecyclerView>(R.id.rvRiwayat)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = RiwayatAdapter(dummyRiwayat)
    }
}
