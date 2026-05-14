package com.example.annisa_rum

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.databinding.ActivityMainBinding
import com.example.annisa_rum.Home.hitung_rumus.SecondActivity
import com.example.annisa_rum.LoginActivity
import com.example.annisa_rum.Home.loginapp.ProfileActivity
import com.example.annisa_rum.Home.loginapp.RegisterActivity
import com.example.annisa_rum.Home.loginapp.WebViewActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Ambil data login dari SharedPreferences
        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean("isLogin", false)

        // 2. Tentukan tujuan berdasarkan status login
        val intent = if (isLogin) {

        } else {
            Intent(this, LoginActivity::class.java)
        }

        binding.btnRumus.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("kirim_judul", "Menghitung Bangun Datar & Ruang")
            intent.putExtra("kirim_desc", "Luas Segitiga dan volume balok")
            startActivity(intent)
        }

        binding.btnCustom1.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("kirim_judul", "Profile")
            intent.putExtra("kirim_desc", "Customize your profile here!")
            startActivity(intent)
        }

        binding.btnCustom2.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            intent.putExtra("kirim_judul", "Sign Up")
            intent.putExtra("kirim_desc", "Make a new Account!")
            startActivity(intent)
        }

        binding.btnWebView.setOnClickListener {
            val intent = Intent(this, WebViewActivity::class.java)
            intent.putExtra("kirim_judul", "Bina Desa")
            startActivity(intent)
        }

        //implementasi sharedpref ke button logout
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Yakin mau keluar?")
                .setPositiveButton("Iya") { dialog, _ ->
                    // 1. Akses SharedPreferences
                    val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
                    val editor = sharedPref.edit()

                    // 2. Hapus key tertentu (isLogin) agar status menjadi false kembali
                    editor.remove("isLogin")
                    editor.apply()

                    // 3. Tutup dialog
                    dialog.dismiss()

                    // 4. Pindah ke LoginActivity dan tutup MainActivity
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Tidak") { _, _ ->
                    Snackbar.make(binding.root, "Logout dibatalkan", Snackbar.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}