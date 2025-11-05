package com.example.hotelbooking.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.databinding.ActivityHotelDetailsBinding
import com.example.hotelbooking.ui.viewmodel.HotelDetailsViewModel

class HotelDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHotelDetailsBinding
    private val viewModel: HotelDetailsViewModel by viewModels()
    private var currentHotel: Hotel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHotelDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadHotelDetails()
        setupBookButton()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun loadHotelDetails() {
        val hotelId = intent.getIntExtra("HOTEL_ID", -1)
        if (hotelId != -1) {
            viewModel.loadHotel(hotelId)
        } else {
            finish()
        }
    }

    private fun setupBookButton() {
        binding.bookNowButton.setOnClickListener {
            currentHotel?.let { hotel ->
                navigateToBooking(hotel)
            }
        }
    }

    private fun observeViewModel() {
        viewModel.hotel.observe(this) { hotel ->
            hotel?.let {
                currentHotel = it
                displayHotelDetails(it)
            } ?: finish()
        }
    }

    private fun displayHotelDetails(hotel: Hotel) {
        binding.hotelNameText.text = hotel.name
        binding.locationText.text = "📍 ${hotel.location}"
        binding.descriptionText.text = hotel.description
        binding.ratingText.text = "★ ${hotel.rating}"
        binding.priceText.text = "$${String.format("%.2f", hotel.pricePerNight)}"
        binding.availabilityText.text = "${hotel.availableRooms} rooms available out of ${hotel.totalRooms}"

        // Display amenities
        val amenitiesText = hotel.amenities.joinToString("\n") { "• $it" }
        binding.amenitiesText.text = amenitiesText
    }

    private fun navigateToBooking(hotel: Hotel) {
        val intent = Intent(this, BookingActivity::class.java).apply {
            putExtra("HOTEL", hotel)
        }
        startActivity(intent)
    }
}
