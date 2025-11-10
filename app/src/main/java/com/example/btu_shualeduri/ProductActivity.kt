package com.example.btu_shualeduri

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.btu_shualeduri.databinding.ActivityMainBinding
import com.example.btu_shualeduri.databinding.ActivityProductBinding

class ProductActivity: AppCompatActivity() {
    private lateinit var binding: ActivityProductBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        onClickListeners()
        setContentView(binding.root)
    }

    private fun onClickListeners(){
        val price = binding.newPriceView.text.toString()
        binding.buttonOrange.setOnClickListener {
            val intent = Intent(this@ProductActivity, CartActivity::class.java)
            intent.putExtra("PRICE",price)
            startActivity(intent)
        }
    }


}