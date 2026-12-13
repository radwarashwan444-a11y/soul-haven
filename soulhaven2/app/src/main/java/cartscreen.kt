package com.example.soulhaven

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    // Sample items inside the cart
    private val cartItems = arrayListOf(
        "Meditation Candle",
        "Relaxation Tea Pack"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val listView = findViewById<ListView>(R.id.listCart)
        val checkoutBtn = findViewById<Button>(R.id.btnCheckout)

        // Display items in cart
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, cartItems)
        listView.adapter = adapter

        // Go to Checkout screen
        checkoutBtn.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))

        }setContentView(R.layout.activity_cart)

    }
}
