package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class signup1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup1)

        // Handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inputs
        val nameInput: EditText = findViewById(R.id.editTextText3)
        val emailInput: EditText = findViewById(R.id.editTextText4)
        val passwordInput: EditText = findViewById(R.id.editTextText5)
        val confirmPasswordInput: EditText = findViewById(R.id.editTextText6)
        val agreeCheckBox: CheckBox = findViewById(R.id.checkBox)
        val signUpButton: Button = findViewById(R.id.button8)
        val loginNowButton: Button = findViewById(R.id.button7)

        // SignUp button click
        signUpButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            val confirmPassword = confirmPasswordInput.text.toString().trim()

            if (!agreeCheckBox.isChecked) {
                Toast.makeText(this, "Please agree to continue", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Add real signup logic here (save user info)
            Toast.makeText(this, "Signup successful!", Toast.LENGTH_SHORT).show()

            // Navigate to LoginActivity
            startActivity(Intent(this@signup1, login2::class.java))
            finish()
        }

        // Login Now button click – no checkbox needed
        loginNowButton.setOnClickListener {
            startActivity(Intent(this@signup1, login2::class.java))
            finish()
        }
    }
}
