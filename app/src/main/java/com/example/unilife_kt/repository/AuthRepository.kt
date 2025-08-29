package com.example.unilife_kt.repository

import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.requests.LoginRequest
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.data.entity.requests.RegisterRequest
import com.example.unilife_kt.data.entity.requests.RegistrationResponse
import retrofit2.Response

class AuthRepository {
    suspend fun login(request: LoginRequest): Response<User> {
        return ApiManager.api.login(request)
    }

    suspend fun register(request: RegisterRequest): Response<RegistrationResponse>{
        return ApiManager.api.register(request)
    }


}