package com.example.annisa_rum.Home.loginapp

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.R
import com.example.annisa_rum.databinding.ActivityRegisterBinding // Pastikan import binding ini benar
import java.util.Calendar

class RegisterActivity : AppCompatActivity() {

    // Gunakan View Binding
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etBornDate.setOnClickListener {
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            val dpd = DatePickerDialog(this, { _, year, monthOfYear, dayOfMonth ->
                val dateString = "$dayOfMonth/${monthOfYear + 1}/$year"
                binding.etBornDate.setText(dateString)
            }, year, month, day)

            dpd.show()
        }

        binding.btnRegister.setOnClickListener {
            val name = binding.etFullName.text.toString()
            val email = binding.etEmail.text.toString()
            val date = binding.etBornDate.text.toString()
            val username = binding.etUsername.text.toString()
            val pass = binding.etPassword.text.toString()
            val confPass = binding.etConfirmPassword.text.toString()

            // Ambil Gender dari RadioGroup
            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId == R.id.rbMale) "M" else "W"

            //Validasi
            if(name.isEmpty() || email.isEmpty() || date.isEmpty() || username.isEmpty() || pass.isEmpty() || confPass.isEmpty()){
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            }else if(pass != confPass){
                Toast.makeText(this, "Password dan Confirm Password Harus sama!", Toast.LENGTH_SHORT).show()
            }else{
                val sp = getSharedPreferences("reg_pref", MODE_PRIVATE)
                val editor = sp.edit()
                editor.putString("name", name)
                editor.putString("email", email)
                editor.putString("date", date)
                editor.putString("gender", gender)
                editor.putString("username", username)
                editor.putString("pass", pass)
                editor.putString("conf_password", confPass)
                editor.apply()

                //pindah halaman
                val intent = Intent(this, ValidateRegisterActivity::class.java)
                startActivity(intent)

            }
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}