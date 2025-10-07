package com.example.nusakids

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageButton
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var rvCerita: RecyclerView
    private val list = ArrayList<Cerita>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        val menuButton: ImageButton = findViewById(R.id.btn_menu)
        menuButton.setOnClickListener { view ->
            showPopupMenu(view)
        }

        rvCerita = findViewById(R.id.rv_cerita)
        rvCerita.setHasFixedSize(true)
        list.addAll(getListCerita())
        tampilkanRecyclerGrid()

        setupBottomNavigation()
    }

    private fun showPopupMenu(anchor: android.view.View) {
        val popup = PopupMenu(this, anchor)
        popup.menuInflater.inflate(R.menu.main_menu, popup.menu)

        popup.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.action_about -> {
                    val intent = Intent(this, AboutActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.action_contact -> {
                    val intent = Intent(this, ContactActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }

        popup.show()
    }


    private fun setupBottomNavigation() {
        val bottomNav: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_history -> {
                    startActivity(Intent(this, RiwayatActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                else -> false
            }
        }
    }

    private fun getListCerita(): ArrayList<Cerita> {
        val data = ArrayList<Cerita>()
        data.add(
            Cerita(
                1, "Malin Kundang", "Sumatra Barat",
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
                listOf(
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
                R.drawable.timun_emas, // Cover
                R.drawable.timun_emas_banner, // Banner
                listOf( // <-- Ganti dengan gambar konten Timun Emas Anda
                    // R.drawable.timun_emas_konten_1,
                    // R.drawable.timun_emas_konten_2,
                    // dst.
                )
            )
        )
        data.add(
            Cerita(
                4, "Roro Jonggrang", "DI Yogyakarta",
                R.drawable.roro_jongrang, // Cover
                R.drawable.roro_jongrang_banner, // Banner
                listOf( // <-- Ganti dengan gambar konten Roro Jonggrang Anda
                    // R.drawable.roro_jonggrang_konten_1,
                    // R.drawable.roro_jonggrang_konten_2,
                    // dst.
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

    private fun tampilkanRecyclerGrid() {
        val gridLayoutManager = androidx.recyclerview.widget.GridLayoutManager(this, 3)
        rvCerita.layoutManager = gridLayoutManager

        val ceritaAdapter = CeritaAdapter(list)
        rvCerita.adapter = ceritaAdapter
    }

}
