package com.example.hotelbooking.data.repository

import com.example.hotelbooking.data.model.Booking
import com.example.hotelbooking.data.model.BookingRequest
import com.example.hotelbooking.data.model.BookingStatus
import com.example.hotelbooking.data.model.Hotel
import java.util.Date
import java.util.concurrent.TimeUnit

class MockDataSource {
    private val hotels = mutableListOf(
        Hotel(
            id = 1,
            name = "Grand Plaza Hotel",
            location = "New York, USA",
            description = "Luxury hotel in the heart of Manhattan with stunning city views. Features world-class amenities and exceptional service.",
            rating = 4.8,
            pricePerNight = 299.99,
            imageUrl = "https://example.com/hotel1.jpg",
            amenities = listOf("WiFi", "Pool", "Gym", "Restaurant", "Spa", "Room Service"),
            totalRooms = 200,
            availableRooms = 45
        ),
        Hotel(
            id = 2,
            name = "Oceanview Resort",
            location = "Miami, USA",
            description = "Beachfront resort offering pristine ocean views and tropical paradise experience.",
            rating = 4.6,
            pricePerNight = 249.99,
            imageUrl = "https://example.com/hotel2.jpg",
            amenities = listOf("WiFi", "Beach Access", "Pool", "Restaurant", "Bar"),
            totalRooms = 150,
            availableRooms = 30
        ),
        Hotel(
            id = 3,
            name = "Mountain Lodge",
            location = "Aspen, USA",
            description = "Cozy mountain retreat perfect for winter getaways and ski enthusiasts.",
            rating = 4.7,
            pricePerNight = 199.99,
            imageUrl = "https://example.com/hotel3.jpg",
            amenities = listOf("WiFi", "Ski Storage", "Fireplace", "Restaurant", "Hot Tub"),
            totalRooms = 80,
            availableRooms = 20
        ),
        Hotel(
            id = 4,
            name = "Downtown Boutique Hotel",
            location = "San Francisco, USA",
            description = "Stylish boutique hotel in the vibrant downtown area with modern amenities.",
            rating = 4.5,
            pricePerNight = 179.99,
            imageUrl = "https://example.com/hotel4.jpg",
            amenities = listOf("WiFi", "Gym", "Restaurant", "Rooftop Bar"),
            totalRooms = 60,
            availableRooms = 15
        ),
        Hotel(
            id = 5,
            name = "Garden Inn & Suites",
            location = "Portland, USA",
            description = "Peaceful hotel surrounded by beautiful gardens and nature trails.",
            rating = 4.4,
            pricePerNight = 149.99,
            imageUrl = "https://example.com/hotel5.jpg",
            amenities = listOf("WiFi", "Garden", "Restaurant", "Free Breakfast"),
            totalRooms = 100,
            availableRooms = 40
        ),
        Hotel(
            id = 6,
            name = "Riverside Luxury Hotel",
            location = "Chicago, USA",
            description = "Elegant hotel along the Chicago River with spectacular architecture views.",
            rating = 4.9,
            pricePerNight = 329.99,
            imageUrl = "https://example.com/hotel6.jpg",
            amenities = listOf("WiFi", "Pool", "Gym", "Spa", "Restaurant", "Concierge"),
            totalRooms = 250,
            availableRooms = 60
        )
    )

    private val bookings = mutableListOf<Booking>()
    private var nextBookingId = 1

    fun getHotels(): List<Hotel> {
        return hotels.toList()
    }

    fun getHotelById(hotelId: Int): Hotel? {
        return hotels.find { it.id == hotelId }
    }

    fun searchHotels(query: String): List<Hotel> {
        if (query.isBlank()) return hotels.toList()

        val lowerQuery = query.lowercase()
        return hotels.filter { hotel ->
            hotel.name.lowercase().contains(lowerQuery) ||
            hotel.location.lowercase().contains(lowerQuery) ||
            hotel.description.lowercase().contains(lowerQuery)
        }
    }

    fun createBooking(bookingRequest: BookingRequest): Booking {
        val hotel = getHotelById(bookingRequest.hotelId)
            ?: throw IllegalArgumentException("Hotel not found")

        val days = TimeUnit.MILLISECONDS.toDays(
            bookingRequest.checkOutDate.time - bookingRequest.checkInDate.time
        )
        val totalPrice = hotel.pricePerNight * days * bookingRequest.numberOfRooms

        val booking = Booking(
            id = nextBookingId++,
            hotelId = hotel.id,
            hotelName = hotel.name,
            guestName = bookingRequest.guestName,
            guestEmail = bookingRequest.guestEmail,
            guestPhone = bookingRequest.guestPhone,
            checkInDate = bookingRequest.checkInDate,
            checkOutDate = bookingRequest.checkOutDate,
            numberOfGuests = bookingRequest.numberOfGuests,
            numberOfRooms = bookingRequest.numberOfRooms,
            totalPrice = totalPrice,
            status = BookingStatus.CONFIRMED
        )

        bookings.add(booking)
        return booking
    }

    fun getBookings(): List<Booking> {
        return bookings.toList()
    }

    fun getBookingById(bookingId: Int): Booking? {
        return bookings.find { it.id == bookingId }
    }

    fun cancelBooking(bookingId: Int): Boolean {
        val bookingIndex = bookings.indexOfFirst { it.id == bookingId }
        if (bookingIndex != -1) {
            val booking = bookings[bookingIndex]
            bookings[bookingIndex] = booking.copy(status = BookingStatus.CANCELLED)
            return true
        }
        return false
    }
}
