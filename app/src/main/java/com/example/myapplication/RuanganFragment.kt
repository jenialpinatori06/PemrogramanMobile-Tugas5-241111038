package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RuanganFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_ruangan, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById<RecyclerView>(R.id.rvRuangan)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = RuanganAdapter(DataRuangan.listRuangan) { ruangan ->
            if (ruangan.status == "Tersedia") {
                Toast.makeText(
                    requireContext(),
                    "✅ Mengajukan peminjaman: ${ruangan.nama}",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    requireContext(),
                    "❌ ${ruangan.nama} sedang dipinjam",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
