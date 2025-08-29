package com.example.unilife_kt.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.unilife_kt.repository.ReservationRepository
import kotlinx.coroutines.launch

class ReservationViewModel : ViewModel() {
    private val repo = ReservationRepository()

    private val _status = MutableLiveData<Int?>()
    val status: LiveData<Int?> = _status

    private val _resId = MutableLiveData<Int?>()
    val resId: LiveData<Int?> = _resId

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun makeReservation(userId: String, slotId: Int, idEvent: Int) {
        viewModelScope.launch {
            _status.value = null
            _error .value = null
            runCatching {
                repo.submitReservation(userId, slotId, idEvent)
            }.onSuccess { response ->
                _status.value = response.response
                _resId.value = response.reservationId
            }.onFailure { t ->
                _error.value = t.localizedMessage
            }
        }
    }
    fun clearStatus() {
        _status.value = null
    }
    fun getResId(): Int{
        return _resId.value?.toInt() ?: 0
    }
}
