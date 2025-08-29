package com.example.unilife_kt.ui.screen.admin

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.unilife_kt.data.entity.Event
import com.example.unilife_kt.data.entity.User
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import com.example.unilife_kt.data.entity.requests.UserResponse

import com.example.unilife_kt.repository.InternalStorageManager
import com.example.unilife_kt.ui.composeNavigation.Screen
import com.example.unilife_kt.viewmodel.HomeAdminViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeAdminScreen(
    navController: NavController,
    user: User,
    context: Context,
) {
    val internalStorageManager = remember { InternalStorageManager() }
    val viewModel: HomeAdminViewModel = viewModel()
    val eventi by viewModel.events.collectAsState()
    val utenti by viewModel.users.collectAsState()
    val deleteResponse by viewModel.response.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    // Chiamata API all'avvio
    LaunchedEffect(Unit) {
        viewModel.getEvents()
        viewModel.getUsers()
        println(viewModel.getEvents())
    }

    LaunchedEffect(deleteResponse) {
        deleteResponse?.let { resp ->
            if (resp.response == 1) {
                snackbarHostState.showSnackbar("Eliminazione avvenuta")
            } else {
                snackbarHostState.showSnackbar("Errore: ${resp.message}")
            }
            viewModel.clearResponse()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            Text(
                text = "Benvenuto, ${user.username} (Admin)",
                fontSize = 20.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            // Selezione Evento
            var expandedEvent by remember { mutableStateOf(false) }
            var selectedEvent by remember { mutableStateOf<Event?>(null) }
            ExposedDropdownMenuBox(
                expanded = expandedEvent,
                onExpandedChange = { expandedEvent = !expandedEvent },
                modifier = Modifier.fillMaxWidth()               // ← consiglio di estenderlo a tutta la larghezza
            ) {
                TextField(
                    value = selectedEvent?.name.orEmpty(),
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Seleziona Evento") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedEvent)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()                                 // ← qui l’ancoraggio
                )
                ExposedDropdownMenu(
                    expanded = expandedEvent,
                    onDismissRequest = { expandedEvent = false }
                ) {
                    eventi.forEach { ev ->
                        DropdownMenuItem(
                            text = { Text(ev.name) },
                            onClick = {
                                selectedEvent = ev
                                expandedEvent = false
                            }
                        )
                    }
                }
            }
            Button(
                onClick = {
                    viewModel.deleteEvent(selectedEvent?.id ?: 0)
                },
                enabled = selectedEvent != null,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor   = MaterialTheme.colorScheme.onError
                )
            ) {
                Text("Elimina Evento Selezionato")
            }

            // Selezione Utente
            var expandedUser by remember { mutableStateOf(false) }
            var selectedUser by remember { mutableStateOf<UserResponse?>(null) }
            ExposedDropdownMenuBox(
                expanded = expandedUser,
                onExpandedChange = { expandedUser = !expandedUser },
                modifier = Modifier.fillMaxWidth()
            ) {
                TextField(
                    value = "${selectedUser?.name.orEmpty()} ${selectedUser?.surname.orEmpty()}",
                    onValueChange = {

                    },
                    readOnly = true,
                    label = { Text("Seleziona Utente") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedUser) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandedUser,
                    onDismissRequest = { expandedUser = false }
                ) {
                    utenti.forEach { usr ->
                        DropdownMenuItem(
                            text = { Text("${usr.name} ${usr.surname}") },
                            onClick = {
                                selectedUser = usr
                                expandedUser = false
                            }
                        )
                    }
                }
            }
            Button(
                onClick = {
                    viewModel.deleteUser(selectedUser?.userId ?: 0)
                },
                enabled = selectedUser != null,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor   = MaterialTheme.colorScheme.onError
                )
            ) {
                Text("Elimina Utente Selezionato")
            }

            Button(
                onClick = {
                    internalStorageManager.deleteFileFromInternalStorage(context)

                    // 2) navigo al Login **azzerrando** tutte le schermate precedenti
                    navController.navigate(Screen.LoginScreen.route) {
                        // qui prendo l’ID della prima destinazione del grafo e la rimuovo (inclusive = true)
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Logout")
            }
        }
    }
}