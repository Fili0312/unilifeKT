package com.example.unilife_kt.ui.screen.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.unilife_kt.ui.components.singleComponents.ReservationCard
import com.example.unilife_kt.ui.composeNavigation.Screen
import androidx.compose.runtime.*
import coil.compose.rememberAsyncImagePainter
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.viewmodel.HomeBaseViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items


@Composable

fun AllReservationView(
    navController: NavController,
    homeBaseVM: HomeBaseViewModel,
    user: User
) {

    val reservations by homeBaseVM.reservations.collectAsState(initial = emptyList())

    LaunchedEffect(Unit) {
        homeBaseVM.getReservations(user.id.toInt())

    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFC4A1A),
                        Color(0xFFF7B733)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                ReservationHeader(navController)
            }

            items(reservations) { res ->
                val painter = rememberAsyncImagePainter(res.eventImage)
                ReservationCard(
                    painter,
                    res.nomeEvento,
                    onViewClick = {
                        navController.navigate(Screen.ReservationView.createRoute(res.idReservation))
                    }
                )
            }
        }
    }

}