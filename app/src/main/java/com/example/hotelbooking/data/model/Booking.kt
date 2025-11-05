package com.example.hotelbooking.data.model

import java.io.Serializable
import java.util.Date

data class Booking(
    val id: Int,
    val hotelId: Int,
    val hotelName: String,
    val guestName: String,
    val guestEmail: String,
    val guestPhone: String,
    val checkInDate: Date,
    val checkOutDate: Date,
    val numberOfGuests: Int,
    val numberOfRooms: Int,
    val totalPrice: Double,
    val status: BookingStatus
) : Serializable

enum class BookingStatus {
    PENDING,
    CONFIRMED,
    CANCELLED,
    COMPLETED
}
