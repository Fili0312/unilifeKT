package com.example.unilife_kt.ui.screen.base

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.unilife_kt.R

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.painter.Painter
import coil.compose.rememberAsyncImagePainter
import com.example.unilife_kt.viewmodel.HomeBaseViewModel
import com.google.relay.compose.EmptyPainter

@Composable
fun ReservationView(
    navController: NavController,
    reservationId: Int,
    homeBaseVM: HomeBaseViewModel
) {
    val reservation = homeBaseVM.getReservationById(reservationId)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(
                    Color(0xFFFC4A1A),
                    Color(0xFFF7B733)
                ))
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ReservationHeader(navController)
            EventInfoCard(
                eventName = reservation?.nomeEvento ?: "",
                dateTime = (reservation?.dataInizio?.toCustomDateTime() ?: "").toString(),
                location = reservation?.via ?: "",
                ticketDetails = reservation?.prenotazione ?: ""
            )
            val painter = rememberAsyncImagePainter(reservation?.qrCode)
            EventQrCard(
                painter,
                instructionText = "Salva il qr-code e ricordati di mostrarlo\nla sera dell’evento!"
            )
        }
    }
}

@Composable
fun ReservationHeader(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(top = 55.dp)
    ) {
        IconButton(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier.size(24.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.arrowback),
                contentDescription = "Indietro"
            )
        }
    }
}

@Composable
fun EventInfoCard(
    eventName: String,
    dateTime: String,
    location: String,
    ticketDetails: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(286.dp),
        shape = RoundedCornerShape(40.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 17.dp, end = 17.dp, top = 20.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(25.dp),
        ) {
            // Titolo multilinea
            Text(
                text = eventName,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 36.sp
                ),
                color = Color.Black,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )
            InfoRow(iconRes = R.drawable.create, text = dateTime)
            InfoRow(iconRes = R.drawable.create, text = location)
            InfoRow(iconRes = R.drawable.create, text = ticketDetails)
        }
    }
}

@Composable
fun InfoRow(iconRes: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = text,
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                lineHeight = 24.sp
            ),
            color = Color(0xFF6B6B6B),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        )
    }
}




@Composable
fun EventQrCard(
    immagineReservation: Painter = EmptyPainter(),
    instructionText: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(362.dp),
        shape = RoundedCornerShape(40.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Mostra il QR _vero_
            Image(
                painter = immagineReservation,
                contentDescription = "QR code prenotazione",
                modifier = Modifier.size(200.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = instructionText,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    lineHeight = 20.sp
                ),
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )
        }
    }
}
