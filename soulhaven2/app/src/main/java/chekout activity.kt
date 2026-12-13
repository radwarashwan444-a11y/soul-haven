package com.example.soulhaven

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val email = findViewById<EditText>(R.id.etCheckoutEmail)
        val card = findViewById<EditText>(R.id.etCard)
        val payBtn = findViewById<Button>(R.id.btnPay)

        // Validate and make a fake payment
        payBtn.setOnClickListener {

            // Email validation
            if (!Utils.isValidEmail(email.text.toString())) {
                email.error = "Invalid email"
                return@setOnClickListener
            }

            // Card validation (simple length check)
            if (card.text.toString().length < 8) {
                card.error = "Card number too short"
                return@setOnClickListener
            }

            // Show a success message
            Toast.makeText(this, "Payment Successful! Thank you 💜", Toast.LENGTH_LONG).show()
            setContentView(R.layout.activity_checkout)
            val email = etCheckoutEmail.text.toString()

            if (!Utils.isValidEmail(email)) {
                etCheckoutEmail.error = "Invalid Email"
            } else {
                // Proceed with payment
            }


        }
    }
}
