package com.example.hotelbooking.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.data.model.BookingRequest
import com.example.hotelbooking.data.repository.HotelRepository

class BookingViewModel : ViewModel() {
    private val repository = HotelRepository()

    private val _bookingResult = MutableLiveData<Result<Booking>>()
    val bookingResult: LiveData<Result<Booking>> = _bookingResult

    fun createBooking(bookingRequest: BookingRequest) {
        try {
            val booking = repository.createBooking(bookingRequest)
            _bookingResult.value = Result.success(booking)
        } catch (e: Exception) {
            _bookingResult.value = Result.failure(e)
        }
    }
}
