package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Bottom Navigation Buttons

        // Home Button → Home1 page
        val btnHome: ImageButton = findViewById(R.id.btnHome)
        btnHome.setOnClickListener {
            val intent = Intent(this, home1::class.java)
            startActivity(intent)
        }

        // Saved Button → Saved page
        val btnSaved: ImageButton = findViewById(R.id.btnSaved)
        btnSaved.setOnClickListener {
            val intent = Intent(this, saved::class.java)
            startActivity(intent)
        }

        // Booking Button → Booking page
        val btnBooking: ImageButton = findViewById(R.id.btnBooking)
        btnBooking.setOnClickListener {
            val intent = Intent(this, Booking::class.java)
            startActivity(intent)
        }

        // Profile button → Already here, so do nothing
        val btnProfile: ImageButton = findViewById(R.id.imageButton7)
        btnProfile.setOnClickListener {
            // Already on Profile page
        }
    }
}
