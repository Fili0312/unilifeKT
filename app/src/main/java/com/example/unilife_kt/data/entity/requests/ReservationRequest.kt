package com.example.unilife_kt.data.entity.requests

data class ReservationRequest(
    val idUser: Int,
    val idSlotService: Int,
    val idEvent: Int,
)
