package com.example.tourism_app.model

data class TourismSpot(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    val rating: Float,
    val price: String,
    val category: String,
    val isFavorite: Boolean = false
)

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val password: String
)