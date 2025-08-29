package com.example.unilife_kt.ui.components.singleComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// --- Layout & foundation ---
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment

// --- Material 3 ---
import androidx.compose.material3.*

// --- Grafica & forme ---
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

// --- Unità di misura ---
import androidx.compose.ui.unit.dp
import com.example.unilife_kt.R
// --- (Opzionale) Preview ---


@Composable
fun ActionBar(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        SearchButton()
    }
}

@Composable
private fun SearchButton(
    modifier: Modifier = Modifier
){
    Surface(
        modifier = modifier
            .size(48.dp)
            .customShadow(
                color = Color.Black,
                alpha = 0.40f,
                shadowRadius = 16.dp,
                borderRadius = 48.dp,
                offsetY = 4.dp
            ),
        color = Color.White,
        shape = CircleShape
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.home_screen_figma_vector),
                contentDescription = "Logo UniLife",
                modifier = Modifier
                    .fillMaxSize()       // il logo riempie il cerchio
                    .padding(8.dp)       // lascia un po’ di respiro
            )


        }
    }
}