package com.pmob.kelasinaja

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class Home : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home)

        setupCards()
    }

    private fun setupCards() {

        setupCard(
            cardId = R.id.card1,
            mapel = "Matematika",
            jadwal = "Senin 13.45 - 15.00 WIB"
        )

        setupCard(
            cardId = R.id.card2,
            mapel = "Biologi",
            jadwal = "Selasa 16.45 - 18.00 WIB"
        )

        setupCard(
            cardId = R.id.card3,
            mapel = "Informatika",
            jadwal = "Jumat 13.45 - 15.00 WIB"
        )

        setupCard(
            cardId = R.id.card4,
            mapel = "Bahasa Inggris",
            jadwal = "Sabtu 13.45 - 15.00 WIB"
        )
    }

    private fun setupCard(cardId: Int, mapel: String, jadwal: String) {

        val card = findViewById<LinearLayout>(cardId)
        val txtMapel = card.findViewById<TextView>(R.id.txtMapel)
        val txtJadwal = card.findViewById<TextView>(R.id.txtJadwal)
        val btnJoin = card.findViewById<Button>(R.id.btnJoin)
        val btnBooking = findViewById<ImageView>(R.id.iconBooking)
        val btnProfile = findViewById<ImageView>(R.id.iconProfile)

        txtMapel.text = mapel
        txtJadwal.text = jadwal

        btnJoin.setOnClickListener {
            Toast.makeText(this, "Join kelas $mapel", Toast.LENGTH_SHORT).show()
        }

        btnBooking.setOnClickListener {
            startActivity(
                Intent(this, BookingClass::class.java)
            )
        }

        // ke PROFILE (nanti)
        btnProfile.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
            finish()
        }
    }
}