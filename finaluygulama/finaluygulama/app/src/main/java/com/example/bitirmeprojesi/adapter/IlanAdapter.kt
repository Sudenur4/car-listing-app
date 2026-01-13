package com.example.finaluygulama.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.finaluygulama.R

class IlanAdapter(
    private val paylasimListesi: ArrayList<HashMap<String, String?>>
) : RecyclerView.Adapter<IlanAdapter.PaylasimHolder>() {

    class PaylasimHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val email: TextView = itemView.findViewById(R.id.recycler_row_email)
        val baslik: TextView = itemView.findViewById(R.id.recycler_row_Baslık)
        val marka: TextView = itemView.findViewById(R.id.recycler_row_marka)
        val model: TextView = itemView.findViewById(R.id.recycler_row_model)
        val fiyat: TextView = itemView.findViewById(R.id.recycler_row_fiyat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaylasimHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recycler_row, parent, false)
        return PaylasimHolder(view)
    }

    override fun onBindViewHolder(holder: PaylasimHolder, position: Int) {
        val p = paylasimListesi[position]
        holder.email.text = p["Email"]
        holder.baslik.text = p["Başlık"]
        holder.marka.text = p["Marka"]
        holder.model.text = p["Model"]
        holder.fiyat.text = p["Fiyat"]
    }

    override fun getItemCount(): Int = paylasimListesi.size
}
