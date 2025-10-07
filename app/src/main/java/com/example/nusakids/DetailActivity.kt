package com.example.nusakids

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.NestedScrollView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CERITA = "EXTRA_CERITA"
    }

    private lateinit var scrollView: NestedScrollView
    private var scrollPosition = 0
    private var judulCerita: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val cerita = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_CERITA, Cerita::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Cerita>(EXTRA_CERITA)
        }

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar_detail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back)
        supportActionBar?.title = cerita?.judul

        val container: LinearLayout = findViewById(R.id.container_konten_cerita)
        scrollView = findViewById(R.id.scrollView_detail)

        if (cerita != null) {
            judulCerita = cerita.judul
            simpanKeRiwayat(cerita)

            val banner = ImageView(this).apply {
                setImageResource(cerita.gambarBanner)
                adjustViewBounds = true
            }
            container.addView(banner)

            for (idGambar in cerita.kontenGambar) {
                val gambarKonten = ImageView(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    setImageResource(idGambar)
                    adjustViewBounds = true
                }
                container.addView(gambarKonten)
            }
        }

        val prefs = getSharedPreferences("scroll_pref", Context.MODE_PRIVATE)
        scrollPosition = prefs.getInt("pos_${judulCerita}", 0)
        scrollView.post {
            scrollView.scrollTo(0, scrollPosition)
        }

    }

    override fun onPause() {
        super.onPause()
        val prefs = getSharedPreferences("scroll_pref", Context.MODE_PRIVATE)
        prefs.edit().putInt("pos_${judulCerita}", scrollView.scrollY).apply()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun simpanKeRiwayat(cerita: Cerita) {
        val prefs = getSharedPreferences("riwayat_pref", Context.MODE_PRIVATE)
        val editor = prefs.edit()
        val gson = Gson()

        val json = prefs.getString("riwayat_list", "[]")
        val type = object : TypeToken<MutableList<Cerita>>() {}.type
        val listRiwayat: MutableList<Cerita> = gson.fromJson(json, type)

        listRiwayat.removeAll { it.judul == cerita.judul }
        listRiwayat.add(0, cerita)

        editor.putString("riwayat_list", gson.toJson(listRiwayat))
        editor.apply()
    }
}
