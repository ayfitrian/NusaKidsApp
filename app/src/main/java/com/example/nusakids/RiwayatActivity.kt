package com.example.nusakids

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class RiwayatActivity : AppCompatActivity() {

    private lateinit var rvRiwayat: RecyclerView
    private lateinit var adapter: CeritaAdapter
    private val listRiwayat = ArrayList<Cerita>()

    private var scrollPosition = 0
    private var scrollOffset = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar_riwayat)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        val btnMenu: ImageButton = findViewById(R.id.btn_menu)
        btnMenu.setOnClickListener { view -> showPopupMenu(view) }

        rvRiwayat = findViewById(R.id.rv_riwayat)
        rvRiwayat.setHasFixedSize(true)
        rvRiwayat.layoutManager = GridLayoutManager(this, 3)

        listRiwayat.addAll(getListRiwayat())
        adapter = CeritaAdapter(listRiwayat)
        rvRiwayat.adapter = adapter

        setupBottomNavigation()
    }

    private fun showPopupMenu(anchor: android.view.View) {
        val popup = android.widget.PopupMenu(this, anchor)
        popup.menuInflater.inflate(R.menu.riwayat_menu, popup.menu)
        popup.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.action_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    true
                }
                R.id.action_contact -> {
                    startActivity(Intent(this, ContactActivity::class.java))
                    true
                }
                R.id.action_clear_history -> {
                    hapusSemuaRiwayat()
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun setupBottomNavigation() {
        val bottomNav: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_history

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_history -> true
                else -> false
            }
        }
    }

    private fun getListRiwayat(): ArrayList<Cerita> {
        val prefs = getSharedPreferences("riwayat_pref", Context.MODE_PRIVATE)
        val gson = Gson()
        val json = prefs.getString("riwayat_list", null)
        val type = object : TypeToken<ArrayList<Cerita>>() {}.type
        return if (json != null) gson.fromJson(json, type) else ArrayList()
    }

    private fun hapusSemuaRiwayat() {
        val prefs = getSharedPreferences("riwayat_pref", Context.MODE_PRIVATE)
        prefs.edit().remove("riwayat_list").apply()
        listRiwayat.clear()
        adapter.notifyDataSetChanged()
    }

    override fun onPause() {
        super.onPause()
        val layoutManager = rvRiwayat.layoutManager as GridLayoutManager
        val view = layoutManager.getChildAt(0)
        scrollOffset = view?.top ?: 0
        scrollPosition = layoutManager.findFirstVisibleItemPosition()
    }

    override fun onResume() {
        super.onResume()
        listRiwayat.clear()
        listRiwayat.addAll(getListRiwayat())
        adapter.notifyDataSetChanged()

        val layoutManager = rvRiwayat.layoutManager as GridLayoutManager
        layoutManager.scrollToPositionWithOffset(scrollPosition, scrollOffset)
    }
}
