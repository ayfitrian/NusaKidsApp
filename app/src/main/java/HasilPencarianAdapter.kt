package com.example.nusakids

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HasilPencarianAdapter(private var listCerita: List<Cerita>) :
    RecyclerView.Adapter<HasilPencarianAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cover: ImageView = view.findViewById(R.id.iv_cover_pencarian)
        val judul: TextView = view.findViewById(R.id.tv_judul_pencarian)
        val asal: TextView = view.findViewById(R.id.tv_asal_pencarian)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hasil_pencarian, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cerita = listCerita[position]

        holder.cover.setImageResource(cerita.gambarCover)
        holder.judul.text = cerita.judul
        holder.asal.text = cerita.asal

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_CERITA, cerita)
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = listCerita.size

    fun updateData(newList: List<Cerita>) {
        listCerita = newList
        notifyDataSetChanged()
    }
}
