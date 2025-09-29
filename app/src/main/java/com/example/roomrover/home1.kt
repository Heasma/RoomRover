package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class home1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home1)

        // Book Now buttons – all go to BookingActivity
        val bookButtons = listOf(
            findViewById<Button>(R.id.bookNow1),
            findViewById<Button>(R.id.bookNow2),
            findViewById<Button>(R.id.bookNow3),
            findViewById<Button>(R.id.bookNow4)
        )

        bookButtons.forEach { button ->
            button.setOnClickListener {
                startActivity(Intent(this, Booking::class.java))
            }
        }

        // Bottom Navigation Buttons
        val navHome = findViewById<ImageButton>(R.id.btnHome)
        val navSaved = findViewById<ImageButton>(R.id.btnSaved)
        val navBooking = findViewById<ImageButton>(R.id.btnBooking)
        val navProfile = findViewById<ImageButton>(R.id.btnProfile)

        navHome.setOnClickListener {
            // Already in Home, do nothing
        }

        navSaved.setOnClickListener {
            startActivity(Intent(this, saved::class.java))
        }

        navBooking.setOnClickListener {
            startActivity(Intent(this, Booking::class.java))
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, profile::class.java))
        }
    }
}
