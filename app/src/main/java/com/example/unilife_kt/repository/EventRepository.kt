package com.example.unilife_kt.repository

import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.Event

class EventRepository {

    suspend fun fetchEventi(): List<Event> {
        return ApiManager.api.getEvents()
    }
}