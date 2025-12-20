package com.pmob.kelasinaja

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Report : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.report)

        val iconHome = findViewById<ImageView>(R.id.iconHome)
        val iconBooking = findViewById<ImageView>(R.id.iconBooking)
        val iconProfile = findViewById<ImageView>(R.id.iconProfile)

        // ke HOME
        iconHome.setOnClickListener {
            startActivity(Intent(this, Home::class.java))
            finish()
        }

        // ke BOOKING
        iconBooking.setOnClickListener {
            startActivity(Intent(this, BookingClass::class.java))
            finish()
        }

        // ke PROFILE (nanti)
        iconProfile.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
            finish()
        }
    }
}