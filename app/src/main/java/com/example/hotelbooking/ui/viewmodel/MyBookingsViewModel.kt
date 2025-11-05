package com.example.hotelbooking.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.data.repository.HotelRepository

class MyBookingsViewModel : ViewModel() {
    private val repository = HotelRepository()

    private val _bookings = MutableLiveData<List<Booking>>()
    val bookings: LiveData<List<Booking>> = _bookings

    init {
        loadBookings()
    }

    fun loadBookings() {
        _bookings.value = repository.getBookings()
    }

    fun cancelBooking(bookingId: Int) {
        repository.cancelBooking(bookingId)
        loadBookings()
    }
}
