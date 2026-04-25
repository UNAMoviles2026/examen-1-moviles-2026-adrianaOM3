package com.moviles.examenmoviles.data

data class space(
    val id: String,
    val name: String,
    val imageUrl: String,
    val description: String,
    val location: String,
    val capacity: Int,
    val pricePerHour: Double,
    val isAvailable: Boolean

)
