package com.example.btu_shualeduri

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.btu_shualeduri.databinding.ActivityCartBinding
import com.example.btu_shualeduri.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        onClickListeners()
        setContentView(binding.root)
        }
    private fun onClickListeners(){
        binding.button.setOnClickListener {
            val intent = Intent(this@MainActivity, ProductActivity::class.java)
            startActivity(intent)
        }
    }

    }
