package com.example.unilife_kt.data.entity.requests

data class RegisterRequest(
    val name: String,
    val surname: String,
    val username: String,
    val email: String,
    val password: String
)
