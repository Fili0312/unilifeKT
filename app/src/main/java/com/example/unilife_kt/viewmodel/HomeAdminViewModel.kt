package com.example.unilife_kt.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.Event
import com.example.unilife_kt.data.entity.requests.GenericResponse
import com.example.unilife_kt.data.entity.requests.UserResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeAdminViewModel : ViewModel(){
    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val  events: StateFlow<List<Event>> get() = _events

    private val _users = MutableStateFlow<List<UserResponse>>(emptyList())
    val  users: StateFlow<List<UserResponse>> get() = _users

    private val _response = MutableStateFlow<GenericResponse?>(null)
    val response: StateFlow<GenericResponse?> = _response


    fun getEvents() = viewModelScope.launch {
        runCatching { ApiManager.api.getEvents() }
            .onSuccess {
                _events.value = it

            }
            .onFailure {
                Log.e("API", "Eventi", it)
            }
    }

    fun getUsers() = viewModelScope.launch {
        runCatching { ApiManager.api.getUsers() }
            .onSuccess {
                _users.value = it
            }
            .onFailure {
                Log.e("API", "Eventi", it)
            }
    }

    fun deleteEvent(idEvent: Int) = viewModelScope.launch{
        runCatching { ApiManager.api.deleteEvent(idEvent) }
            .onSuccess {
                _response.value = it
            }
            .onFailure {
                Log.e("API", "Utenti", it)
            }

    }

    fun deleteUser(idUser: Int) = viewModelScope.launch{
        runCatching { ApiManager.api.deleteUser(idUser) }
            .onSuccess {
                _response.value = it
            }
            .onFailure {
                Log.e("API", "Utenti", it)
            }

    }
    fun clearResponse() {
        _response.value = null
    }
}