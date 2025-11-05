package com.example.hotelbooking.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.databinding.ActivityMainBinding
import com.example.hotelbooking.ui.adapter.HotelAdapter
import com.example.hotelbooking.ui.viewmodel.HotelListViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: HotelListViewModel by viewModels()
    private lateinit var hotelAdapter: HotelAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupSearchView()
        setupFab()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
    }

    private fun setupRecyclerView() {
        hotelAdapter = HotelAdapter(emptyList()) { hotel ->
            navigateToHotelDetails(hotel)
        }

        binding.hotelsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = hotelAdapter
        }
    }

    private fun setupSearchView() {
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchHotels(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupFab() {
        binding.myBookingsFab.setOnClickListener {
            navigateToMyBookings()
        }
    }

    private fun observeViewModel() {
        viewModel.hotels.observe(this) { hotels ->
            hotelAdapter.updateHotels(hotels)
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    private fun navigateToHotelDetails(hotel: Hotel) {
        val intent = Intent(this, HotelDetailsActivity::class.java).apply {
            putExtra("HOTEL_ID", hotel.id)
        }
        startActivity(intent)
    }

    private fun navigateToMyBookings() {
        val intent = Intent(this, MyBookingsActivity::class.java)
        startActivity(intent)
    }
}
