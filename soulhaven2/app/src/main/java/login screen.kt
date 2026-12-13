package com.example.soulhaven

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.etEmail)
        val pass = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val goRegister = findViewById<Button>(R.id.btnGoRegister)

        loginBtn.setOnClickListener {
            if (!Utils.isValidEmail(email.text.toString())) {
                email.error = "Invalid Email"
                return@setOnClickListener
            }

            if (!Utils.isValidPassword(pass.text.toString())) {
                pass.error = "Password must be 6+ characters"
                return@setOnClickListener
            }

            startActivity(Intent(this, HomeActivity::class.java))
        }

        goRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
            val email = Email.text.toString()
            val password = etPassword.text.toString()

            if (!Utils.isValidEmail(email)) {
                etEmail.error = "Invalid Email"
            } else if (!Utils.isValidPassword(password)) {
                etPassword.error = "Password must be at least 6 characters"
            } else {
                // Proceed to Home
            }

        }
    }
}

