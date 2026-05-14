package com.example.annisa_rum.Home.hitung_rumus

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.R
import com.example.annisa_rum.databinding.ActivityProfileBinding
import com.example.annisa_rum.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Pastikan binding sudah di-inflate di awal onCreate
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = intent.getStringExtra("kirim_judul") ?: "Kalkulator"

// Logika tombol back di Toolbar
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.activity_second)

        val etAlas = findViewById<EditText>(R.id.etAlas)
        val etTinggi = findViewById<EditText>(R.id.etTinggi)
        val btnSegitiga = findViewById<Button>(R.id.btnSegitiga)
        val tvHasilSegitiga = findViewById<TextView>(R.id.tvHasilSegitiga)

        val etPanjang = findViewById<EditText>(R.id.etPanjang)
        val etLebar = findViewById<EditText>(R.id.etLebar)
        val etTinggiBalok = findViewById<EditText>(R.id.etTinggiBalok)
        val btnBalok = findViewById<Button>(R.id.btnBalok)
        val tvHasilBalok = findViewById<TextView>(R.id.tvHasilBalok)

        btnSegitiga.setOnClickListener {
            val alasText = etAlas.text.toString() // input text gbs bisa langsung diubah ke integer, harus ubah ke string dulu baru bisa diubah ke double
            val tinggiText = etTinggi.text.toString()

            if (alasText.isEmpty() || tinggiText.isEmpty()) {
                Toast.makeText(this, "Input tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                val alas = alasText.toDouble()
                val tinggi = tinggiText.toDouble()
                val hasil = 0.5 * alas * tinggi
                tvHasilSegitiga.text = "Hasil Luas Segitiga: $hasil"
            }
        }

        btnBalok.setOnClickListener {
            val panjangText = etPanjang.text.toString()
            val lebarText = etLebar.text.toString()
            val tinggiText = etTinggiBalok.text.toString()

            if (panjangText.isEmpty() || lebarText.isEmpty() || tinggiText.isEmpty()) {
                Toast.makeText(this, "Input tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                val panjang = panjangText.toDouble()
                val lebar = lebarText.toDouble()
                val tinggi = tinggiText.toDouble()
                val hasil = panjang * lebar * tinggi
                tvHasilBalok.text = "Hasil Volume Balok: $hasil"
            }
        }
        val judulDiterima = intent.getStringExtra("kirim_judul")
        val descDiterima = intent.getStringExtra("kirim_desc")
        binding.tvJudul.text = judulDiterima
        binding.desc.text = descDiterima

    }
}
