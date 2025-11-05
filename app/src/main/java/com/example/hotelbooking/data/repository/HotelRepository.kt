package com.example.hotelbooking.data.repository

import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.data.model.BookingRequest
import com.example.hotelbooking.data.model.Hotel

class HotelRepository {
    private val dataSource = MockDataSource()

    fun getHotels(): List<Hotel> {
        return dataSource.getHotels()
    }

    fun getHotelById(hotelId: Int): Hotel? {
        return dataSource.getHotelById(hotelId)
    }

    fun searchHotels(query: String): List<Hotel> {
        return dataSource.searchHotels(query)
    }

    fun createBooking(bookingRequest: BookingRequest): Booking {
        return dataSource.createBooking(bookingRequest)
    }

    fun getBookings(): List<Booking> {
        return dataSource.getBookings()
    }

    fun getBookingById(bookingId: Int): Booking? {
        return dataSource.getBookingById(bookingId)
    }

    fun cancelBooking(bookingId: Int): Boolean {
        return dataSource.cancelBooking(bookingId)
    }
}
