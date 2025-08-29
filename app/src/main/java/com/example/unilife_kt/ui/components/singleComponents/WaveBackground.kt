package com.example.unilife_kt.ui.components.singleComponents

// --- Jetpack Compose core ---
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// --- Layout & foundation ---
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

// --- Material 3 ---
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.Alignment

// --- Grafica & forme ---
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

// --- Unità di misura ---
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// --- (Opzionale) Preview ---
import androidx.compose.ui.unit.sp
import com.example.unilife_kt.homescreenfigma.shantellSans


@Composable
fun WaveBackground(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFFF886F),
    height: Dp = 240.dp,
    amplitude: Float = 80f,
    content: @Composable BoxScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(WaveShape(amplitude))
            .height(height)
            .background(color)
    ) {

        /* 🔹 ICONE + TESTO IN UNA ROW */
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp, end = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "PROFILO",
                fontSize = 38.sp,
                fontFamily = shantellSans,
                fontWeight = FontWeight.Bold,
                color = Color.White,              // o quello che preferisci
                textAlign = TextAlign.End
            )
            Spacer(Modifier.width(85.dp))         // spazio fra testo e icona
            ProfileIcon(size = 180.dp)             // icona più piccola
        }

        /* resto del contenuto */
        Box(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 10.dp),
            content = content
        )
    }
}


@Composable
fun ProfileIcon(
    modifier: Modifier = Modifier,
    size: Dp = 180.dp,                     // diametro
    fondo: Color = Color(0xFFFF886F)      // colore cerchio
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(fondo),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,      // icona profilo standard
            contentDescription = "Icona profilo",
            tint = Color(
                alpha = 63,
                red = 0,
                green = 0,
                blue = 0
            ),
            modifier = Modifier.size(size * 0.55f)   // icona interna ~55 %
        )
    }
}
