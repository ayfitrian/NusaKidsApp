package com.example.nusakids

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class SearchActivity : AppCompatActivity() {

    private lateinit var etSearch: EditText
    private lateinit var btnHapusTeks: ImageButton
    private lateinit var btnKembali: ImageButton
    private lateinit var rvHasilPencarian: RecyclerView
    private lateinit var tvHasilKosong: TextView

    private val semuaCeritaList = ArrayList<Cerita>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        etSearch = findViewById(R.id.et_search)
        btnHapusTeks = findViewById(R.id.btn_hapus_teks)
        btnKembali = findViewById(R.id.btn_kembali)
        rvHasilPencarian = findViewById(R.id.rv_hasil_pencarian)
        tvHasilKosong = findViewById(R.id.tv_hasil_kosong)

        semuaCeritaList.addAll(getListCerita())

        setupRecyclerView()
        setupListeners()
    }

    private fun setupRecyclerView() {
        rvHasilPencarian.layoutManager = GridLayoutManager(this, 3)
    }

    private fun setupListeners() {
        btnKembali.setOnClickListener { finish() }
        btnHapusTeks.setOnClickListener { etSearch.text.clear() }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                btnHapusTeks.visibility = if (query.isNotEmpty()) View.VISIBLE else View.GONE
                filterCerita(query)
            }
        })
    }

    private fun filterCerita(query: String) {
        val hasilFilter = semuaCeritaList.filter {
            it.judul.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
        }

        if (hasilFilter.isEmpty() && query.isNotEmpty()) {
            rvHasilPencarian.visibility = View.GONE
            tvHasilKosong.visibility = View.VISIBLE
        } else {
            rvHasilPencarian.visibility = View.VISIBLE
            tvHasilKosong.visibility = View.GONE
            rvHasilPencarian.adapter = CeritaAdapter(ArrayList(hasilFilter))
        }
    }

    private fun getListCerita(): ArrayList<Cerita> {
        val data = ArrayList<Cerita>()
        data.add(
            Cerita(
                1,
                "Malin Kundang",
                "Sumatra Barat",
                R.drawable.malin_kundang,
                R.drawable.malin_kundang_banner,
                listOf(
                    R.drawable.malin_kundang_konten1,
                    R.drawable.malin_kundang_konten2,
                    R.drawable.malin_kundang_konten3,
                    R.drawable.malin_kundang_konten4,
                    R.drawable.malin_kundang_konten5,
                    R.drawable.malin_kundang_konten6,
                    R.drawable.malin_kundang_konten7,
                    R.drawable.malin_kundang_konten8,
                    R.drawable.malin_kundang_konten9
                )
            )
        )
        data.add(
            Cerita(
                2, "Jaka Tarub", "Jawa Tengah",
                R.drawable.jaka_tarub,
                R.drawable.jaka_tarub_banner,
                listOf( //
                    R.drawable.jaka_tarub_konten1,
                    R.drawable.jaka_tarub_konten2,
                    R.drawable.jaka_tarub_konten3,
                    R.drawable.jaka_tarub_konten4,
                    R.drawable.jaka_tarub_konten5,
                    R.drawable.jaka_tarub_konten6,
                    R.drawable.jaka_tarub_konten7,
                    R.drawable.jaka_tarub_konten8,
                    R.drawable.jaka_tarub_konten9
                )
            )
        )
        data.add(
            Cerita(
                3, "Timun Emas", "Jawa Tengah",
                R.drawable.timun_emas,
                R.drawable.timun_emas_banner,
                listOf(

                )
            )
        )
        data.add(
            Cerita(
                4, "Roro Jonggrang", "DI Yogyakarta",
                R.drawable.roro_jongrang,
                R.drawable.roro_jongrang_banner,
                listOf(

                )
            )
        )
        data.add(
            Cerita(
                5, "Keong Mas", "Jawa Timur",
                R.drawable.keong_mas,
                R.drawable.keong_mas_banner,
                listOf(

                )
            )
        )
        data.add(
            Cerita(
                6, "Bawang Merah Bawang Putih", "Jawa Timur",
                R.drawable.bawang_merah,
                R.drawable.bawang_merah_banner,
                listOf(

                )
            )
        )
        return data
    }
}