package com.example.unilife_kt.data.entity

data class User(
    val id: String,
    val username: String,
    val email: String,
    val name: String,
    val surname: String,
    val attivo: Boolean,
    val token: String,
    var ruolo: String,
    val phone: String
)