package com.example.nusakids

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar_contact)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val btnEmail: Button = findViewById(R.id.btn_email)
        val btnInstagram: Button = findViewById(R.id.btn_instagram)

        btnEmail.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:soedirmatif@gmail.com")
            }
            startActivity(Intent.createChooser(emailIntent, "Kirim Email"))
        }

        btnInstagram.setOnClickListener {
            val instagramUrl = "http://instagram.com/nusakids_id"
            val instagramIntent = Intent(Intent.ACTION_VIEW, Uri.parse(instagramUrl))
            startActivity(instagramIntent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}