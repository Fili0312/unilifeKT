package com.example.unilife_kt.ui.components.singleComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.painter.Painter
import com.google.relay.compose.EmptyPainter


@Composable
fun ReservationCard(
    immagineReservation: Painter = EmptyPainter(),
    eventName: String,
    onViewClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(40.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 0.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1) Immagine che riempie l'altezza, rapporto 1:1
            Image(
                painter = immagineReservation,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxHeight()
                    .aspectRatio(1f)              // rapporto 1:1
                    .clip(RoundedCornerShape(32.dp))
            )

            Spacer(Modifier.width(16.dp))

            // 2) Parte destra con testo in alto e bottone in basso a destra
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(top = 25.dp)
                    .weight(1f),                  // occupa tutto lo spazio orizzontale rimasto
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Titolo in alto
                Text(
                    text = eventName,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    color = Color(0xFF010000),
                    maxLines = 1
                )

                // Bottone in basso, allineato a destra
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                contentAlignment = Alignment.Center
                ) {
                    GradientButton(
                        text = "Vedi",
                        onClick = onViewClick,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(width = 96.dp, height = 48.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFC4A1A),
                        Color(0xFFF7B733)
                    )
                )
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
