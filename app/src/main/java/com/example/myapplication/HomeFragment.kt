package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    private var username: String = "Pengguna"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil username dari Activity
        username = activity?.intent?.getStringExtra("username") ?: "Pengguna"

        val tvUsername = view.findViewById<TextView>(R.id.tvUsername)
        tvUsername.text = username

        // Stats
        val tersedia = DataRuangan.getRuanganTersedia()
        val dipinjam = DataRuangan.listRuangan.filter { it.status == "Dipinjam" }
        view.findViewById<TextView>(R.id.tvStatRuangan).text = DataRuangan.listRuangan.size.toString()
        view.findViewById<TextView>(R.id.tvStatTersedia).text = tersedia.size.toString()
        view.findViewById<TextView>(R.id.tvStatPeminjaman).text = dipinjam.size.toString()

        // RecyclerView ruangan tersedia (hanya tampilkan di beranda)
        val rvHome = view.findViewById<RecyclerView>(R.id.rvRuanganHome)
        rvHome.layoutManager = LinearLayoutManager(requireContext())
        rvHome.adapter = RuanganAdapter(tersedia) { ruangan ->
            android.widget.Toast.makeText(
                requireContext(),
                "Meminjam: ${ruangan.nama}",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
        rvHome.isNestedScrollingEnabled = false

        // Shortcut ke fragment Ruangan
        view.findViewById<View>(R.id.cardCariRuangan).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RuanganFragment())
                .addToBackStack(null)
                .commit()
        }

        // Shortcut ke fragment Riwayat
        view.findViewById<View>(R.id.cardRiwayat).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RiwayatFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}
