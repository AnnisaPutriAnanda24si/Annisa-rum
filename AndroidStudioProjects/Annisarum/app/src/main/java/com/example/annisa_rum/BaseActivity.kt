package com.example.annisa_rum

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.annisa_rum.About.AboutFragment
import com.example.annisa_rum.Profile.ProfileFragment
import com.example.annisa_rum.Setting.SettingFragment
import com.example.annisa_rum.databinding.ActivityBaseBinding

class BaseActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBaseBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_base)

        binding = ActivityBaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Toolbar sebagai Action Bar
        setSupportActionBar(binding.toolbar)

        // 2. Memberikan judul secara dinamis (opsional, bisa dari intent)
//        supportActionBar?.title = intent.getStringExtra("kirim_judul") ?: "Profil"

        // 3. Mengaktifkan tombol "Back" pada Toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 4. Logika ketika tombol Back ditekan
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.bottomNavView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.nav_about -> {
                    replaceFragment(AboutFragment())
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                R.id.nav_setting -> {
                    replaceFragment(SettingFragment())
                    true
                }
                else -> false
            }
        }
    }
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            //.addToBackStack(null) -> ini kita nonaktifkan agar saat back langsung keluar aplikasi
            .commit()
    }

        }