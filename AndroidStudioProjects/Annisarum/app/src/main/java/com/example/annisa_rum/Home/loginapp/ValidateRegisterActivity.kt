package com.example.annisa_rum.Home.loginapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.annisa_rum.BaseActivity
import com.example.annisa_rum.LoginActivity
import com.example.annisa_rum.R
import com.example.annisa_rum.databinding.ActivityValidateRegisterBinding

class ValidateRegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityValidateRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityValidateRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //ambil sp
        val sharedPref = getSharedPreferences("reg_pref", MODE_PRIVATE)
        val name = sharedPref.getString("name", "")
        val email = sharedPref.getString("email", "")
        val date = sharedPref.getString("date", "")
        val gender = sharedPref.getString("gender", "")
        val username = sharedPref.getString("username", "")
        val pass = sharedPref.getString("pass", "")
        val confPass = sharedPref.getString("conf_password", "")

        //tampilkan pakai binding
        binding.tvValName.text = "Nama: $name"
        binding.tvValEmail.text = "Email: $email"
        binding.tvValDate.text = "Tgl Lahir: $date"
        binding.tvValGender.text = "Gender: $gender"
        binding.tvValUsername.text = "Username: $username"

        //btnback
        binding.btnBack.setOnClickListener {
            finish()
        }

        //btnsubmit
        binding.btnSubmit.setOnClickListener {
            if (name.isNullOrEmpty() || email.isNullOrEmpty() || date.isNullOrEmpty() || username.isNullOrEmpty() || pass.isNullOrEmpty() || confPass.isNullOrEmpty())
            {

            }else if(pass != confPass){

            }else{
                // Tampilkan Dialog Registrasi Berhasil
                AlertDialog.Builder(this)
                    .setTitle("Informasi")
                    .setMessage("Registrasi Berhasil!\nSelamat bergabung, $name")
                    .setPositiveButton("OK") { _, _ ->
                        val sp = getSharedPreferences("user_pref", MODE_PRIVATE)
                        val editor = sp.edit()
                        editor.putString("reg_username", username)
                        editor.putString("reg_password", pass)
//                        editor.putBoolean("isLogin", true)
                        editor.apply()
                        val intent = Intent(this, LoginActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                    }
                    .show()
            }
        }


        }
    }