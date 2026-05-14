package com.example.annisa_rum.Home.loginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.annisa_rum.databinding.ActivityWelcomeBinding
class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
