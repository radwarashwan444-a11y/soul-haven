package com.example.soulhaven

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class WishlistActivity : AppCompatActivity() {

    // Sample wishlist items
    private val wishlistItems = arrayListOf(
        "Meditation Candle",
        "Stress Relief Book",
        "Relaxation Tea Pack",
        "Yoga Mat"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wishlist)

        val listView = findViewById<ListView>(R.id.listWishlist)
        val goToCart = findViewById<Button>(R.id.btnGoCart)

        // Set the adapter to show items in ListView
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, wishlistItems)
        listView.adapter = adapter

        // Navigate to Cart screen
        goToCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            package com.example.soulhaven

            import android.content.Intent
                    import android.os.Bundle
                    import android.widget.*
                    import androidx.appcompat.app.AppCompatActivity

            class WishlistActivity : AppCompatActivity() {

                // Sample wishlist items
                private val wishlistItems = arrayListOf(
                    "Meditation Candle",
                    "Stress Relief Book",
                    "Relaxation Tea Pack",
                    "Yoga Mat"
                )

                override fun onCreate(savedInstanceState: Bundle?) {
                    super.onCreate(savedInstanceState)
                    setContentView(R.layout.activity_wishlist)

                    val listView = findViewById<ListView>(R.id.listWishlist)
                    val shareEmail = findViewById<EditText>(R.id.etShareEmail)
                    val goToCart = findViewById<Button>(R.id.btnGoCart)

                    // Display items
                    val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, wishlistItems)
                    listView.adapter = adapter

                    // Navigate to Cart
                    goToCart.setOnClickListener {
                        startActivity(Intent(this, CartActivity::class.java))
                    }

                    // Optional: validate email if user wants to share wishlist
                    shareEmail.setOnFocusChangeListener { _, hasFocus ->
                        if (!hasFocus) { // user finished typing
                            val emailText = shareEmail.text.toString()
                            if (emailText.isNotEmpty() && !Utils.isValidEmail(emailText)) {
                                shareEmail.error = "Invalid Email"
                                val emailText = etShareEmail.text.toString()
                                if (emailText.isNotEmpty() && !Utils.isValidEmail(emailText)) {
                                    etShareEmail.error = "Invalid Email"
                                }

                            }
                        }
                    }
                }
            }

        }
    }
}
