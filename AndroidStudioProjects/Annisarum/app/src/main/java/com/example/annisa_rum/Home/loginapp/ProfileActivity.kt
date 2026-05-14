package com.example.annisa_rum.Home.loginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.databinding.ActivityProfileBinding // Import binding yang benar

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Toolbar sebagai Action Bar
        setSupportActionBar(binding.toolbar)

        // 2. Memberikan judul secara dinamis (opsional, bisa dari intent)
        supportActionBar?.title = intent.getStringExtra("kirim_judul") ?: "Profil"

        // 3. Mengaktifkan tombol "Back" pada Toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 4. Logika ketika tombol Back ditekan
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Set data lainnya
        binding.tvName.text = "Laiba Ahmar"
        binding.tvContact.text = "laibaahmar@gmail.com | +01 234 567 89"

        val judulDiterima = intent.getStringExtra("kirim_judul")
        val descDiterima = intent.getStringExtra("kirim_desc")

        binding.tvName.text = judulDiterima
        binding.tvContact.text = descDiterima

        binding.headerBg.setOnClickListener {
            finish()
        }
    }
}