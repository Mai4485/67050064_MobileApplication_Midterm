package com.example.mobileapp_midterm_67050064

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var etName: EditText
    private lateinit var etDate: EditText
    private lateinit var etRoom: EditText
    private lateinit var btnBook: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etDate = findViewById(R.id.etDate)
        etRoom = findViewById(R.id.etRoom)
        btnBook = findViewById(R.id.btnBook)

        btnBook.setOnClickListener { onBookClicked() }
    }

    private fun onBookClicked() {
        val name = etName.text.toString().trim()
        val date = etDate.text.toString().trim()
        val room = etRoom.text.toString().trim()

        if (name.isEmpty() || date.isEmpty() || room.isEmpty()) {
            Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบทุกช่อง", Toast.LENGTH_SHORT).show()
            return
        }

        // 1. รวมข้อมูลเป็น object เดียว (data class ที่เป็น Parcelable)
        val booking = Booking(
            guestName = name,
            bookingDate = date,
            roomName = room
        )

        // 2. สร้าง Intent ไปยัง Activity2 แล้วแนบข้อมูลผ่าน putExtra
        val intent = Intent(this, BookingConfirmActivity::class.java)
        intent.putExtra(EXTRA_BOOKING, booking)
        startActivity(intent)
    }

    companion object {
        const val EXTRA_BOOKING = "extra_booking"
    }
}
