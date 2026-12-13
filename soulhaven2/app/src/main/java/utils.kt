package com.example.soulhaven

import android.util.Patterns

object Utils {

    /**
     * Validate email format
     * Returns true if email is valid, false otherwise
     */
    fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    /**
     * Validate password length
     * Returns true if password has at least 6 characters
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    /**
     * Confirm password match
     * Returns true if password and confirmPassword are the same
     */
    fun isPasswordMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }
}
