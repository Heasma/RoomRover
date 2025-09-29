package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageButton

class Findtheroom1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_findtheroom1)

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Skip Button -> go to ChatBooking page
        val skipButton: Button = findViewById(R.id.button)
        skipButton.setOnClickListener {
            val intent = Intent(this, chat1::class.java)
            startActivity(intent)
        }

        // Arrow Button -> go to Location page
        val arrowButton: ImageButton = findViewById(R.id.imageButton2)
        arrowButton.setOnClickListener {
            val intent = Intent(this, location2::class.java)
            startActivity(intent)
        }

        // Removed auto-move handler
    }
}
