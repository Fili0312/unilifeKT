package com.example.unilife_kt.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.Font

import androidx.compose.ui.unit.sp
import com.example.unilife_kt.R

// Set of Material typography styles to start with

val AfacadFontFamily = FontFamily(
    Font(R.font.relay_afacad_regular, FontWeight.Normal),
    Font(R.font.relay_afacad_medium, FontWeight.Medium),
    Font(R.font.relay_afacad_semibold, FontWeight.SemiBold),
    Font(R.font.relay_afacad_bold, FontWeight.Bold)
)

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = AfacadFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = AfacadFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelLarge = TextStyle(
        fontFamily = AfacadFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
    // Aggiungi altre varianti se vuoi (headline, title, ecc.)
)