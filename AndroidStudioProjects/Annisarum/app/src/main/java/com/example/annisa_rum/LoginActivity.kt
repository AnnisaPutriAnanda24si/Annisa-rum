package com.example.annisa_rum

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.Home.loginapp.RegisterActivity
import com.example.annisa_rum.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        binding.signUp.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnLogin.setOnClickListener {
            //Ambil imputan
            val username = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
            val savedUsername = sharedPref.getString("reg_username", null)
            val savedPassword = sharedPref.getString("reg_password", null)

            //validasi
            if(username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Email atau Password Tidak Boleh Kosong!", Toast.LENGTH_SHORT).show()
            }else if(password == username){
//                if (username == savedUsername && password == savedPassword)
//                {
                    // Simpan status login ke SharedPreferences
                    val editor = sharedPref.edit()
                    editor.putBoolean("isLogin", true)
                    editor.apply()

                    // Pindah ke MainActivity
                    val intent = Intent(this, BaseActivity::class.java)
                    startActivity(intent)
                    finish()
//                }else{
//                    Toast.makeText(this, "Username atau Passowrd belum terdaftar, silahkan kembali ke Register", Toast.LENGTH_SHORT).show()
//                }
            }else{
                Toast.makeText(this, "Password atau Email Salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}