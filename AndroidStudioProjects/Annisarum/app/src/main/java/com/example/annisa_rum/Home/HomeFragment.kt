package com.example.annisa_rum

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.annisa_rum.Home.TabLayout.TabLayoutActivity
import com.example.annisa_rum.databinding.FragmentHomeBinding
import com.example.annisa_rum.Home.hitung_rumus.SecondActivity
import com.example.annisa_rum.Home.loginapp.ProfileActivity
import com.example.annisa_rum.Home.loginapp.RegisterActivity
import com.example.annisa_rum.Home.loginapp.WebViewActivity
import com.google.android.material.snackbar.Snackbar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    // Properti ini hanya valid antara onCreateView dan onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Logika Cek Login (Opsional di Fragment)
        // Biasanya cek login dilakukan di Activity utama, tapi jika ingin di sini:
        val sharedPref = requireActivity().getSharedPreferences("user_pref", MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean("isLogin", false)

        if (!isLogin) {
            val intent = Intent(requireContext(), LoginActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        // 2. Tombol Rumus
        binding.btnRumus.setOnClickListener {
            val intent = Intent(requireContext(), SecondActivity::class.java)
            intent.putExtra("kirim_judul", "Menghitung Bangun Datar & Ruang")
            intent.putExtra("kirim_desc", "Luas Segitiga dan volume balok")
            startActivity(intent)
        }

        // 3. Tombol Profile (Custom 1)
        binding.btnCustom1.setOnClickListener {
            val intent = Intent(requireContext(), ProfileActivity::class.java)
            intent.putExtra("kirim_judul", "Profile")
            intent.putExtra("kirim_desc", "Customize your profile here!")
            startActivity(intent)
        }

        // 4. Tombol Register (Custom 2)
        binding.btnCustom2.setOnClickListener {
            val intent = Intent(requireContext(), RegisterActivity::class.java)
            intent.putExtra("kirim_judul", "Sign Up")
            intent.putExtra("kirim_desc", "Make a new Account!")
            startActivity(intent)
        }

        // 5. Tombol WebView
        binding.btnWebView.setOnClickListener {
            val intent = Intent(requireContext(), WebViewActivity::class.java)
            intent.putExtra("kirim_judul", "Bina Desa")
            startActivity(intent)
        }

        binding.btnSearch.setOnClickListener {
            // Membuka Halaman Search (E-Commerce Kuliner)
            val intent = Intent(requireContext(), SearchActivity::class.java)
            startActivity(intent)
        }

        binding.btnTab.setOnClickListener {
            val intent = Intent(requireContext(), TabLayoutActivity::class.java)
            startActivity(intent)
        }

        // 6. Tombol Logout
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Logout")
                .setMessage("Yakin mau keluar?")
                .setPositiveButton("Iya") { dialog, _ ->
                    // Akses SharedPreferences
                    val editor = sharedPref.edit()
                    editor.remove("isLogin")
                    editor.apply()

                    dialog.dismiss()

                    // Pindah ke LoginActivity dan tutup Activity Utama
                    val intent = Intent(requireContext(), SplashScreenActivity::class.java)
                    startActivity(intent)
                    requireActivity().finish()
                }
                .setNegativeButton("Tidak") { _, _ ->
                    Snackbar.make(binding.root, "Logout dibatalkan", Snackbar.LENGTH_SHORT).show()
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}