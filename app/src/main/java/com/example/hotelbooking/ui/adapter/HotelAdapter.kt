package com.example.hotelbooking.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hotelbooking.data.model.Hotel
import com.example.hotelbooking.databinding.ItemHotelBinding

class HotelAdapter(
    private var hotels: List<Hotel>,
    private val onHotelClick: (Hotel) -> Unit
) : RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    inner class HotelViewHolder(private val binding: ItemHotelBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(hotel: Hotel) {
            binding.hotelNameText.text = hotel.name
            binding.locationText.text = "📍 ${hotel.location}"
            binding.descriptionText.text = hotel.description
            binding.ratingText.text = "★ ${hotel.rating}"
            binding.priceText.text = "$${String.format("%.2f", hotel.pricePerNight)}"
            binding.availabilityText.text = "${hotel.availableRooms} rooms available"

            binding.root.setOnClickListener {
                onHotelClick(hotel)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val binding = ItemHotelBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HotelViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        holder.bind(hotels[position])
    }

    override fun getItemCount(): Int = hotels.size

    fun updateHotels(newHotels: List<Hotel>) {
        hotels = newHotels
        notifyDataSetChanged()
    }
}
