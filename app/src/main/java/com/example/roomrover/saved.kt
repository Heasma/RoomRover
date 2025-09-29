package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class saved : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_saved)

        // Padding for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Room Card "Book Now" Button
        findViewById<Button>(R.id.bookNow2).setOnClickListener {
            startActivity(Intent(this, Booking::class.java))
        }

        //  Bottom Navigation Buttons
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            startActivity(Intent(this, home1::class.java))
        }

        findViewById<ImageButton>(R.id.imageButton6).setOnClickListener {
            // Already on saved page
        }

        findViewById<ImageButton>(R.id.btnBooking).setOnClickListener {
            startActivity(Intent(this, Booking::class.java))
        }

        findViewById<ImageButton>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, profile::class.java))
        }
    }
}
