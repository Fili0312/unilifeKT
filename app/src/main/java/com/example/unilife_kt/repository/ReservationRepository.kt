package com.example.unilife_kt.repository

import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.requests.ReservationRequest
import com.example.unilife_kt.data.entity.requests.ReservationResponse

class ReservationRepository {
    suspend fun submitReservation(userId: String, slotId: Int, idEvent: Int): ReservationResponse {
        return ApiManager.api.submit_reservation(
            ReservationRequest(userId.toInt(), slotId, idEvent)
        )
    }
}

