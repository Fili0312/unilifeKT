package com.example.unilife_kt.viewmodel
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.Category
import com.example.unilife_kt.data.entity.Event
import com.example.unilife_kt.data.entity.requests.EventRequest
import com.example.unilife_kt.data.entity.requests.GenericResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeGestoreViewModel : ViewModel(){

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val  events: StateFlow<List<Event>> get() = _events

    private val _selectedEvent = MutableStateFlow<Event?>(null)
    val selectedEvent: StateFlow<Event?> = _selectedEvent

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _eventResult = MutableStateFlow<GenericResponse?>(null)
    val eventResult: StateFlow<GenericResponse?> = _eventResult

    private val _createResponse = MutableStateFlow<GenericResponse?>(null)
    val createResponse: StateFlow<GenericResponse?> = _createResponse

    fun getCategories() = viewModelScope.launch {
        runCatching { ApiManager.api.getCategory() }
            .onSuccess { _categories.value = it }
            .onFailure {
                Log.e("API", "Categorie", it)
                _error.value = "Errore categorie"
            }
    }

    fun getFilteredCategories() = viewModelScope.launch {
        runCatching { ApiManager.api.getCategory() }
            .onSuccess {
                _categories.value = it.filter { it.CodCategoria == 1 }
            }
            .onFailure {
                Log.e("API", "Categorie", it)
                _error.value = "Errore categorie"
            }
    }


    fun createEvent(event: EventRequest) = viewModelScope.launch {
        _error.value = null
        println("prima del suiccesso " + event)
        runCatching { ApiManager.api.createEvent(event) }
            .onSuccess { resp ->
                println("on successo " + resp)
                println("on succesos evento  " + event)
                _createResponse.value = resp
                _eventResult.value = resp
                if (resp.response != 1) {
                    // response = 0 → un errore previsto
                    _error.value = resp.message
                    println(resp.message)
                    _createResponse.value = resp
                }
            }
            .onFailure { resp ->
                println(resp.message)
                println("on errore " )
            }
    }

    fun getEventsByUser(userId: Int) = viewModelScope.launch {
        runCatching { ApiManager.api.getEventsByUser(userId) }
            .onSuccess {
                _events.value = it
                println(events.value)
            }
            .onFailure {
                Log.e("API", "Eventi", it)
                _error.value = "Errore eventi"
            }
    }

    fun clearEventResult() {
        _eventResult.value = null
    }

    fun selectEvent(event: Event) {
        _selectedEvent.value = event
        println("selezioanto" + _selectedEvent.value)
    }
}