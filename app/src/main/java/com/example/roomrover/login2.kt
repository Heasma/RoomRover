package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class login2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login2)

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Views
        val emailInput: EditText = findViewById(R.id.editTextText)
        val passwordInput: EditText = findViewById(R.id.editTextText2)
        val loginButton: Button = findViewById(R.id.button6)
        val createNowButton: Button = findViewById(R.id.button9)
        val forgotPasswordButton: Button = findViewById(R.id.button2)

        // Login button click
        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            } else {
                // TODO: Implement real authentication logic here
                val intent = Intent(this, home1::class.java)
                startActivity(intent)
                finish()
            }
        }

        // Create Now button click
        createNowButton.setOnClickListener {
            val intent = Intent(this, signup1::class.java)
            startActivity(intent)
        }

        // Forgot Password click
        forgotPasswordButton.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Forgot Password")
                .setMessage("Please enter your email and name to reset password.")
                .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                .setCancelable(true)
                .show()
        }
    }
}
