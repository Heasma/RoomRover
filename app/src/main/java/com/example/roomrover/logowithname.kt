package com.example.roomrover

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class logowithname : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logowithname)


        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Findtheroom1::class.java)
            startActivity(intent)
            finish()
        }, 3000)
    }
}
