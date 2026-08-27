package com.example.mobileapp_midterm_67050064

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class BookingConfirmActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_confirm)

        val tvGuestName = findViewById<TextView>(R.id.tvGuestName)
        val tvRoomName = findViewById<TextView>(R.id.tvRoomName)
        val tvFrom = findViewById<TextView>(R.id.tvFrom)

        val booking = getBookingFromIntent()
        booking?.let {
            tvGuestName.text = it.guestName
            tvRoomName.text = it.roomName
            tvFrom.text = getString(R.string.from_label_format, it.guestName)
        }
    }

    private fun getBookingFromIntent(): Booking? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(MainActivity.EXTRA_BOOKING, Booking::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(MainActivity.EXTRA_BOOKING)
        }
    }
}
