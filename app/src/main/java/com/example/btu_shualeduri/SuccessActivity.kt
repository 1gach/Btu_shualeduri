package com.example.btu_shualeduri

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.btu_shualeduri.databinding.ActivityMainBinding
import com.example.btu_shualeduri.databinding.ActivitySuccesfulBinding

class SuccessActivity: AppCompatActivity() {
    private lateinit var binding: ActivitySuccesfulBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccesfulBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

}