package com.pmob.kelasinaja

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingClass : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.booking)

        val spinnerMapel = findViewById<Spinner>(R.id.spinnerMapel)
        val spinnerJadwal = findViewById<Spinner>(R.id.spinnerJadwal)
        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val btnBook = findViewById<Button>(R.id.btnBook)

        // DATA SPINNER
        val mapelList = arrayOf(
            "Pilih Mata Pelajaran",
            "Matematika",
            "Fisika",
            "Biologi",
            "Kimia",
            "Bahasa Inggris"
        )

        val jadwalList = arrayOf(
            "Pilih Jadwal",
            "Senin 13.45 - 15.00",
            "Selasa 10.00 - 11.30",
            "Rabu 08.00 - 09.30",
            "Kamis 13.00 - 14.30"
        )

        spinnerMapel.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, mapelList)

        spinnerJadwal.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, jadwalList)

        btnBook.setOnClickListener {
            val mapel = spinnerMapel.selectedItem.toString()
            val jadwal = spinnerJadwal.selectedItem.toString()
            val nama = edtNama.text.toString()
            val email = edtEmail.text.toString()

            if (mapel == "Pilih Mata Pelajaran" ||
                jadwal == "Pilih Jadwal" ||
                nama.isEmpty() ||
                email.isEmpty()
            ) {
                Toast.makeText(this, "Lengkapi semua data", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Booking berhasil\n$mapel\n$jadwal",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}