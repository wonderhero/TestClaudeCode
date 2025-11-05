package com.example.hotelbooking.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.data.repository.HotelRepository

class HotelListViewModel : ViewModel() {
    private val repository = HotelRepository()

    private val _hotels = MutableLiveData<List<Hotel>>()
    val hotels: LiveData<List<Hotel>> = _hotels

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadHotels()
    }

    fun loadHotels() {
        _isLoading.value = true
        // Simulate network delay
        _hotels.value = repository.getHotels()
        _isLoading.value = false
    }

    fun searchHotels(query: String) {
        _isLoading.value = true
        _hotels.value = repository.searchHotels(query)
        _isLoading.value = false
    }
}
