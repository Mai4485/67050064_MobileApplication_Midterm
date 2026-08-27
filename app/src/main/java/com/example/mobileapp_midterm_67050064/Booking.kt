package com.example.mobileapp_midterm_67050064
import android.os.Parcel
import android.os.Parcelable

data class Booking(
    val guestName: String,
    val bookingDate: String,
    val roomName: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        guestName = parcel.readString() ?: "",
        bookingDate = parcel.readString() ?: "",
        roomName = parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(guestName)
        parcel.writeString(bookingDate)
        parcel.writeString(roomName)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<Booking> {
        override fun createFromParcel(parcel: Parcel): Booking = Booking(parcel)
        override fun newArray(size: Int): Array<Booking?> = arrayOfNulls(size)
    }
}