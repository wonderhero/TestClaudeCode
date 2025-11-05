package com.example.hotelbooking.data.model

import java.io.Serializable

data class Hotel(
    val id: Int,
    val name: String,
    val location: String,
    val description: String,
    val rating: Double,
    val pricePerNight: Double,
    val imageUrl: String,
    val amenities: List<String>,
    val totalRooms: Int,
    val availableRooms: Int
) : Serializable
