package com.example.btu_shualeduri

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.btu_shualeduri.databinding.ActivityCartBinding

class CartActivity: AppCompatActivity() {
        private lateinit var binding: ActivityCartBinding
         lateinit var  price : String
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityCartBinding.inflate(layoutInflater)

            price = intent.getStringExtra("PRICE")?: "0"
            binding.priceTV.text = price
            onClickListeners()

            setContentView(binding.root)
        }


    private fun onClickListeners(){
        val defaultPrice = price.toInt()
        var quantity = binding.amountTv.text.toString().toInt()
        binding.minusBtn.setOnClickListener {
            quantity -= 1
            val newPrice = defaultPrice * quantity
            binding.amountTv.text = quantity.toString()
            binding.totalPriceTV.text = newPrice.toString()


        }
        binding.plusBtn.setOnClickListener {
            quantity+= 1
            val newPrice = defaultPrice * quantity
            binding.amountTv.text = quantity.toString()
            binding.totalPriceTV.text = newPrice.toString()
        }
        binding.placeOrderButton.setOnClickListener {
            val intent = Intent(this@CartActivity, SuccessActivity::class.java)
            startActivity(intent)
        }
        binding.backBtn.setOnClickListener {
            val intent = Intent(this, ProductActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}