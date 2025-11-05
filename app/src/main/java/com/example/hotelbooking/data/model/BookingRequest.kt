package com.example.hotelbooking.data.model

import java.util.Date

data class BookingRequest(
    val hotelId: Int,
    val guestName: String,
    val guestEmail: String,
    val guestPhone: String,
    val checkInDate: Date,
    val checkOutDate: Date,
    val numberOfGuests: Int,
    val numberOfRooms: Int
)
