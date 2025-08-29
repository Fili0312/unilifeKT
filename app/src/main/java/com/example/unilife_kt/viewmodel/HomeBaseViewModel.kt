package com.example.unilife_kt.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.Category
import com.example.unilife_kt.data.entity.Event
import com.example.unilife_kt.data.entity.Reservation
import com.example.unilife_kt.data.entity.SlotService
import com.example.unilife_kt.data.entity.requests.GenericResponse
import com.example.unilife_kt.data.entity.requests.SlotServicesRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeBaseViewModel : ViewModel(

) {
    private val _buttonEnabled = MutableStateFlow(true)
    val buttonEnabled: StateFlow<Boolean> = _buttonEnabled

    // categorie
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val  categories: StateFlow<List<Category>> get() = _categories

    private val _slotService = MutableStateFlow<List<SlotService>>(emptyList())
    val slotService: StateFlow<List<SlotService>> get() = _slotService

    private val _reservations = MutableStateFlow<List<Reservation>>(emptyList())
    val reservations: StateFlow<List<Reservation>> get() = _reservations

    // eventi (tutti) + lista filtrata
    private val _events = MutableStateFlow<List<Event>>(emptyList())
    private val _filteredEvents = MutableStateFlow<List<Event>>(emptyList())
    val  events: StateFlow<List<Event>> get() = _events
    val  filteredEvents: StateFlow<List<Event>> get() = _filteredEvents

    private val _error = MutableStateFlow<String?>(null)
    val error : StateFlow<String?> get() = _error

    private val _selectedEvent = MutableStateFlow<Event?>(null)
    val selectedEvent: StateFlow<Event?> = _selectedEvent

    // nel ViewModel
    private val _genericResponse = MutableLiveData<GenericResponse>()
    val genericResponse: LiveData<GenericResponse> = _genericResponse


    fun selectEvent(event: Event) {
        _selectedEvent.value = event
    }

    fun clearSelectedEvent() {
        _selectedEvent.value = null
    }

    fun getEventById(id: Int): Event? =
        _filteredEvents.value.find { it.id == id }

    fun getCategories() = viewModelScope.launch {
        runCatching { ApiManager.api.getCategory() }
            .onSuccess { _categories.value = it }
            .onFailure {
                Log.e("API", "Categorie", it)
                _error.value = "Errore categorie"
            }
    }

    fun getEvents() = viewModelScope.launch {
        runCatching { ApiManager.api.getEvents() }
            .onSuccess {
                _events.value         = it
                _filteredEvents.value = it   // di default: tutti
            }
            .onFailure {
                Log.e("API", "Eventi", it)
                _error.value = "Errore eventi"
            }
    }

    /** Filtra per ID categoria; se `catId == null` mostra tutti. */
    fun filterEvents(catId: Int?) {
        _filteredEvents.value =
            if (catId == null) {
                _events.value
            }
            else {
                _events.value.filter { it.codCategoria == catId }
            }
    }
    fun getCategoryById(catId: Int): Category? =
        _categories.value.firstOrNull {
            it.CodCategoria == catId
        }

    fun getSlotService(eventId: Int){

        viewModelScope.launch {
            runCatching {
                ApiManager.api.get_slot_service(SlotServicesRequest(eventId))
            }
                .onSuccess { slots ->
                    _slotService.value = slots     // qui aggiorno davvero

                }
                .onFailure {
                    _error.value = "Errore Slots"
                }
        }

    }

    fun getReservations(idUser: Int){
        viewModelScope.launch {
            runCatching {
                ApiManager.api.getPrenotazioniByUser(idUser)
            }
                .onSuccess { res ->
                    _reservations.value = res

                }
                .onFailure {
                    _error.value = "Errore Reservation"
                }
        }
    }

    fun getReservationById(resId: Int): Reservation? =
        _reservations.value.firstOrNull {
            it.idReservation == resId
        }

    fun clearSession() {
        // resetto lo stato del bottone
        _buttonEnabled.value = true
        // ...altri clear
    }
}
