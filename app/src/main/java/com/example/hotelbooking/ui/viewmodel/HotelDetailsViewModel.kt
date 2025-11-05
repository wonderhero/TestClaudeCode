package com.example.hotelbooking.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.data.repository.HotelRepository

class HotelDetailsViewModel : ViewModel() {
    private val repository = HotelRepository()

    private val _hotel = MutableLiveData<Hotel?>()
    val hotel: LiveData<Hotel?> = _hotel

    fun loadHotel(hotelId: Int) {
        _hotel.value = repository.getHotelById(hotelId)
    }
}
