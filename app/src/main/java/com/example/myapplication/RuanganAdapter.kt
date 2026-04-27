package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RuanganAdapter(
    private val listRuangan: List<Ruangan>,
    private val onItemClick: ((Ruangan) -> Unit)? = null
) : RecyclerView.Adapter<RuanganAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvIcon: TextView = view.findViewById(R.id.tvIconRuangan)
        val tvNama: TextView = view.findViewById(R.id.tvNamaRuangan)
        val tvKapasitas: TextView = view.findViewById(R.id.tvKapasitas)
        val tvFasilitas: TextView = view.findViewById(R.id.tvFasilitas)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ruangan, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = listRuangan.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ruangan = listRuangan[position]
        holder.tvIcon.text = ruangan.icon
        holder.tvNama.text = ruangan.nama
        holder.tvKapasitas.text = "Kapasitas: ${ruangan.kapasitas}"
        holder.tvFasilitas.text = ruangan.fasilitas

        holder.tvStatus.text = ruangan.status
        if (ruangan.status == "Tersedia") {
            holder.tvStatus.setTextColor(Color.parseColor("#2E7D32"))
            holder.tvStatus.setBackgroundColor(Color.parseColor("#E8F5E9"))
        } else {
            holder.tvStatus.setTextColor(Color.parseColor("#C62828"))
            holder.tvStatus.setBackgroundColor(Color.parseColor("#FFEBEE"))
        }

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(ruangan)
        }
    }
}
