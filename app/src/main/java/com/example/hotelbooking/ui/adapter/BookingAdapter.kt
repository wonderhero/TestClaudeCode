package com.example.hotelbooking.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.data.model.BookingStatus
import com.example.hotelbooking.databinding.ItemBookingBinding
import java.text.SimpleDateFormat
import java.util.Locale

class BookingAdapter(
    private var bookings: List<Booking>,
    private val onCancelClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    inner class BookingViewHolder(private val binding: ItemBookingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(booking: Booking) {
            binding.bookingIdText.text = "Booking #${booking.id}"
            binding.hotelNameText.text = booking.hotelName
            binding.guestNameText.text = "Guest: ${booking.guestName}"
            binding.datesText.text = "Check-in: ${dateFormat.format(booking.checkInDate)} - " +
                    "Check-out: ${dateFormat.format(booking.checkOutDate)}"
            binding.detailsText.text = "${booking.numberOfGuests} Guests • ${booking.numberOfRooms} Room(s)"
            binding.totalPriceText.text = "$${String.format("%.2f", booking.totalPrice)}"
            binding.statusText.text = booking.status.name

            // Set status color
            when (booking.status) {
                BookingStatus.CONFIRMED -> {
                    binding.statusText.setBackgroundColor(Color.parseColor("#4CAF50"))
                }
                BookingStatus.PENDING -> {
                    binding.statusText.setBackgroundColor(Color.parseColor("#FF9800"))
                }
                BookingStatus.CANCELLED -> {
                    binding.statusText.setBackgroundColor(Color.parseColor("#F44336"))
                }
                BookingStatus.COMPLETED -> {
                    binding.statusText.setBackgroundColor(Color.parseColor("#2196F3"))
                }
            }

            // Show cancel button only for confirmed or pending bookings
            if (booking.status == BookingStatus.CONFIRMED || booking.status == BookingStatus.PENDING) {
                binding.cancelButton.visibility = View.VISIBLE
                binding.cancelButton.setOnClickListener {
                    onCancelClick(booking)
                }
            } else {
                binding.cancelButton.visibility = View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        holder.bind(bookings[position])
    }

    override fun getItemCount(): Int = bookings.size

    fun updateBookings(newBookings: List<Booking>) {
        bookings = newBookings
        notifyDataSetChanged()
    }
}
