package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Booking : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_booking)

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Home Button → Home1 page
        val btnHome: ImageButton = findViewById(R.id.btnHome)
        btnHome.setOnClickListener {
            val intent = Intent(this, home1::class.java)
            startActivity(intent)
        }

        // Arrow click -> Home1 Activity
        val arrowButton = findViewById<ImageButton>(R.id.imageButton5)
        arrowButton.setOnClickListener {
            val intent = Intent(this, home1::class.java)
            startActivity(intent)
        }

        // Confirm Booking click -> ConfirmBooking Activity
        val confirmButton = findViewById<Button>(R.id.button22)
        confirmButton.setOnClickListener {
            val intent = Intent(this, confirmbooking::class.java)
            startActivity(intent)
        }
    }
}
