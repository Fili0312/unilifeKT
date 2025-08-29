package com.example.unilife_kt.data.entity.requests

data class EventRequest(
    val name: String,
    val description: String,
    val via: String,
    val codCategory: Int,
    val nameService: String = "senza servizio",
    val numService: Int = 0,
    val photo: String,
    val utente: String,
    val dateStart: String,
    val dateEnd: String,

)

