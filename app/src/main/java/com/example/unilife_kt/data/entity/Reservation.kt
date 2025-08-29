package com.example.unilife_kt.data.entity

data class Reservation(
    val idReservation: Int,
    val idUser: Int,
    val idSlot: Int,
    val entrato: Int,
    val qrCode: String,
    val nomeEvento: String,
    val dataInizio: String,
    val dataFine: String,
    val via: String,
    val prenotazione: String,
    val eventImage: String
)
