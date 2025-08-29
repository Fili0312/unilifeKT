package com.example.unilife_kt.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unilife_kt.data.entity.requests.LoginRequest
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.repository.AuthRepository
import com.example.unilife_kt.repository.InternalStorageManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import kotlinx.coroutines.delay

class LoginViewModel : ViewModel() {
    private val repository = AuthRepository()
    private val storageManager = InternalStorageManager()
    private var userString: String = ""
    private val _loginResult = MutableStateFlow<User?>(null)
    val loginResult: StateFlow<User?> = _loginResult
    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError

    fun login(context: Context, email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.login(LoginRequest(email, password))
                if (response.isSuccessful) {
                    val user = response.body()
                    _loginResult.value = user
                    _loginError.value = null
                    println("Utente:" + user)
                    userString = "id:" + user?.id + "-" + "username:" + user?.username + "-" + "email:" + user?.email + "-" + "name:" + user?.name + "-" + "surname:" + user?.surname + "-" + "ruolo:" + user?.ruolo + "-" + "token:" + user?.token + "-"
                    storageManager.saveFileToInternalStorage(context, userString)

                } else {
                    _loginError.value = "Email o password errati"
                    println(_loginError)
                    // reset errore dopo 3 secondi
                    delay(3000)
                    _loginError.value = null
                }
            } catch (e: Exception) {
                _loginError.value = "Errore di connessione"
                println(_loginError)
                delay(3000)
                _loginError.value = null
            }
        }
    }

    fun getUser() : User? {
        var loading=false
        while (!loading){
            if(loginResult.value!=null){
                loading=true
            }

        }
        return loginResult.value
    }

    fun reset() {
        _loginResult.value = null
        _loginError.value  = null
    }

}
