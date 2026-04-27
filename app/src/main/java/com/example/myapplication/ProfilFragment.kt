package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class ProfilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profil, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val username = activity?.intent?.getStringExtra("username") ?: "Pengguna"
        val email = "$username@Widyatama.ac.id"

        view.findViewById<TextView>(R.id.tvProfilNama).text = username
        view.findViewById<TextView>(R.id.tvProfilEmail).text = email
        view.findViewById<TextView>(R.id.tvInfoNama).text = username
        view.findViewById<TextView>(R.id.tvInfoEmail).text = email

        // Stats
        view.findViewById<TextView>(R.id.tvStatTotal).text = "5"
        view.findViewById<TextView>(R.id.tvStatAktif).text = "1"
        view.findViewById<TextView>(R.id.tvStatSelesai).text = "4"

        view.findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            Toast.makeText(requireContext(), "Berhasil keluar", Toast.LENGTH_SHORT).show()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
