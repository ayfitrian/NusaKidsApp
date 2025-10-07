package com.example.nusakids

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CeritaAdapter(private val listCerita: ArrayList<Cerita>) :
    RecyclerView.Adapter<CeritaAdapter.ListViewHolder>() {

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgCover: ImageView = itemView.findViewById(R.id.iv_cover)
        val tvJudul: TextView = itemView.findViewById(R.id.tv_judul)
        val tvAsal: TextView = itemView.findViewById(R.id.tv_asal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cerita, parent, false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int = listCerita.size

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val cerita = listCerita[position]

        holder.imgCover.setImageResource(cerita.gambarCover)
        holder.tvJudul.text = cerita.judul
        holder.tvAsal.text = cerita.asal

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_CERITA, cerita)
            context.startActivity(intent)
        }
    }
}
