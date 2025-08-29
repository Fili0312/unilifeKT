package com.example.unilife_kt.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unilife_kt.data.entity.requests.RegisterRequest
import com.example.unilife_kt.data.entity.requests.RegistrationResponse
import com.example.unilife_kt.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject

class RegistrationViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _registerError = MutableStateFlow<String?>(null)
    val registerError: StateFlow<String?> = _registerError
    private val _fieldErrors = MutableStateFlow<Map<String, String>>(emptyMap())
    val fieldErrors: StateFlow<Map<String, String>> = _fieldErrors

    private val _registrationResult = MutableStateFlow<RegistrationResponse?>(null)
    val registrationResult: MutableStateFlow<RegistrationResponse?> = _registrationResult

    fun registerUser(nome: String, cognome: String, username: String, email: String, password: String){
        viewModelScope.launch {
            // reset stati
            _registerError.value = null
            _fieldErrors.value = emptyMap()

            val response = repository.register(
                RegisterRequest(nome, cognome, username, email, password)
            )

            when {
                response.isSuccessful -> {
                    _registrationResult.value = response.body()
                }
                response.code() == 422 -> {
                    // leggi il testo JSON
                    val json = response.errorBody()?.string().orEmpty()
                    val root = JSONObject(json)
                    // messaggio generico
                    _registerError.value = root.optString("message")
                    // estrae ogni primo errore per campo
                    val errs = mutableMapOf<String,String>()
                    val errorsObj = root.getJSONObject("errors")
                    errorsObj.keys().forEach { field ->
                        val arr = errorsObj.getJSONArray(field)
                        if (arr.length() > 0) {
                            errs[field] = arr.getString(0)
                        }
                    }
                    _fieldErrors.value = errs
                }
                else -> {
                    _registerError.value = response.errorBody()?.string()
                        ?: "Errore imprevisto: ${response.code()}"
                }
            }
        }
    }
    fun clearRegistrationResult() {
        _registrationResult.value = null
    }
}