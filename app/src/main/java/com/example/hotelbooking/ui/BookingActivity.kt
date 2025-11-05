package com.example.hotelbooking.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.hotelbooking.R
import com.example.hotelbooking.data.model.BookingRequest
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.databinding.ActivityBookingBinding
import com.example.hotelbooking.ui.viewmodel.BookingViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class BookingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookingBinding
    private val viewModel: BookingViewModel by viewModels()
    private lateinit var hotel: Hotel
    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    private var checkInDate: Date? = null
    private var checkOutDate: Date? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadHotel()
        setupDatePickers()
        setupTextWatchers()
        setupConfirmButton()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun loadHotel() {
        hotel = intent.getSerializableExtra("HOTEL") as? Hotel ?: run {
            finish()
            return
        }
        binding.hotelNameText.text = hotel.name
    }

    private fun setupDatePickers() {
        val calendar = Calendar.getInstance()

        binding.checkInDateEditText.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    checkInDate = calendar.time
                    binding.checkInDateEditText.setText(dateFormat.format(checkInDate!!))
                    calculateTotalPrice()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).apply {
                datePicker.minDate = System.currentTimeMillis()
            }.show()
        }

        binding.checkOutDateEditText.setOnClickListener {
            if (checkInDate == null) {
                Toast.makeText(this, "Please select check-in date first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    checkOutDate = calendar.time
                    binding.checkOutDateEditText.setText(dateFormat.format(checkOutDate!!))
                    calculateTotalPrice()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).apply {
                datePicker.minDate = checkInDate!!.time + TimeUnit.DAYS.toMillis(1)
            }.show()
        }
    }

    private fun setupTextWatchers() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                calculateTotalPrice()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        binding.numberOfRoomsEditText.addTextChangedListener(textWatcher)
    }

    private fun calculateTotalPrice() {
        val checkIn = checkInDate
        val checkOut = checkOutDate
        val roomsText = binding.numberOfRoomsEditText.text.toString()

        if (checkIn != null && checkOut != null && roomsText.isNotEmpty()) {
            val numberOfRooms = roomsText.toIntOrNull() ?: 0
            val days = TimeUnit.MILLISECONDS.toDays(checkOut.time - checkIn.time)
            val totalPrice = hotel.pricePerNight * days * numberOfRooms
            binding.totalPriceText.text = "$${String.format("%.2f", totalPrice)}"
        } else {
            binding.totalPriceText.text = "$0.00"
        }
    }

    private fun setupConfirmButton() {
        binding.confirmBookingButton.setOnClickListener {
            if (validateInputs()) {
                createBooking()
            }
        }
    }

    private fun validateInputs(): Boolean {
        val guestName = binding.guestNameEditText.text.toString()
        val guestEmail = binding.guestEmailEditText.text.toString()
        val guestPhone = binding.guestPhoneEditText.text.toString()
        val numberOfGuests = binding.numberOfGuestsEditText.text.toString()
        val numberOfRooms = binding.numberOfRoomsEditText.text.toString()

        return when {
            guestName.isBlank() -> {
                binding.guestNameLayout.error = "Please enter guest name"
                false
            }
            guestEmail.isBlank() -> {
                binding.guestEmailLayout.error = "Please enter email"
                false
            }
            guestPhone.isBlank() -> {
                binding.guestPhoneLayout.error = "Please enter phone number"
                false
            }
            checkInDate == null -> {
                Toast.makeText(this, "Please select check-in date", Toast.LENGTH_SHORT).show()
                false
            }
            checkOutDate == null -> {
                Toast.makeText(this, "Please select check-out date", Toast.LENGTH_SHORT).show()
                false
            }
            numberOfGuests.isBlank() -> {
                binding.numberOfGuestsLayout.error = "Please enter number of guests"
                false
            }
            numberOfRooms.isBlank() -> {
                binding.numberOfRoomsLayout.error = "Please enter number of rooms"
                false
            }
            else -> true
        }
    }

    private fun createBooking() {
        val bookingRequest = BookingRequest(
            hotelId = hotel.id,
            guestName = binding.guestNameEditText.text.toString(),
            guestEmail = binding.guestEmailEditText.text.toString(),
            guestPhone = binding.guestPhoneEditText.text.toString(),
            checkInDate = checkInDate!!,
            checkOutDate = checkOutDate!!,
            numberOfGuests = binding.numberOfGuestsEditText.text.toString().toInt(),
            numberOfRooms = binding.numberOfRoomsEditText.text.toString().toInt()
        )

        viewModel.createBooking(bookingRequest)
    }

    private fun observeViewModel() {
        viewModel.bookingResult.observe(this) { result ->
            result.fold(
                onSuccess = { booking ->
                    showBookingConfirmation(booking.id)
                },
                onFailure = { error ->
                    Toast.makeText(this, "Booking failed: ${error.message}", Toast.LENGTH_LONG).show()
                }
            )
        }
    }

    private fun showBookingConfirmation(bookingId: Int) {
        AlertDialog.Builder(this)
            .setTitle("Booking Confirmed!")
            .setMessage("Your booking has been confirmed. Booking ID: $bookingId")
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
}
