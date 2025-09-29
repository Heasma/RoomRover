package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageButton

class location2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_location2)

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Buttons
        val skipButton: Button = findViewById(R.id.button3)
        val arrowButton: ImageButton = findViewById(R.id.imageButton)

        // Skip button -> go to ChatBook page
        skipButton.setOnClickListener {
            val intent = Intent(this, chat1::class.java)
            startActivity(intent)
        }

        // Arrow button -> go to ChatBook page
        arrowButton.setOnClickListener {
            val intent = Intent(this, chat1::class.java)
            startActivity(intent)
        }

        // Removed auto-move handler
    }
}
