package com.example.hotelbooking.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.databinding.ActivityMyBookingsBinding
import com.example.hotelbooking.ui.adapter.BookingAdapter
import com.example.hotelbooking.ui.viewmodel.MyBookingsViewModel

class MyBookingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMyBookingsBinding
    private val viewModel: MyBookingsViewModel by viewModels()
    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyBookingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter(emptyList()) { booking ->
            showCancelConfirmation(booking)
        }

        binding.bookingsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MyBookingsActivity)
            adapter = bookingAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.bookings.observe(this) { bookings ->
            if (bookings.isEmpty()) {
                binding.emptyTextView.visibility = View.VISIBLE
                binding.bookingsRecyclerView.visibility = View.GONE
            } else {
                binding.emptyTextView.visibility = View.GONE
                binding.bookingsRecyclerView.visibility = View.VISIBLE
                bookingAdapter.updateBookings(bookings)
            }
        }
    }

    private fun showCancelConfirmation(booking: Booking) {
        AlertDialog.Builder(this)
            .setTitle("Cancel Booking")
            .setMessage("Are you sure you want to cancel this booking?")
            .setPositiveButton("Yes") { _, _ ->
                viewModel.cancelBooking(booking.id)
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadBookings()
    }
}
