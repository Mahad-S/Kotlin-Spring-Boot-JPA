package se.yrgo.theater.domain


data class Seat(
    val seatRow: Char,
    val seatNum: Int,
    val price: Int,
    val description: String
)

