package com.example.unilife_kt.formpage

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.unilife_kt.R

val roboto: FontFamily = FontFamily.Default
val afacad: FontFamily = FontFamily(
    Font(R.font.relay_afacad_bold, weight = FontWeight.W700, style = FontStyle.Normal),
    Font(R.font.relay_afacad_bold_italic, weight = FontWeight.W700, style = FontStyle.Italic),
    Font(R.font.relay_afacad_italic, weight = FontWeight.W400, style = FontStyle.Italic),
    Font(R.font.relay_afacad_medium, weight = FontWeight.W500, style = FontStyle.Normal),
    Font(R.font.relay_afacad_medium_italic, weight = FontWeight.W500, style = FontStyle.Italic),
    Font(R.font.relay_afacad_regular, weight = FontWeight.W400, style = FontStyle.Normal),
    Font(R.font.relay_afacad_semibold, weight = FontWeight.W600, style = FontStyle.Normal),
    Font(R.font.relay_afacad_semibold_italic, weight = FontWeight.W600, style = FontStyle.Italic)
)