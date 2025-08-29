package com.example.unilife_kt.ui.components.singleComponents

import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

/**
 * Un semplice testo cliccabile da usare in schermate di login / registrazione.
 *
 * @param modifier  Opzionale Modifier di Compose.
 * @param text      Il contenuto da mostrare (default: "Non hai un account? Registrati").
 * @param onClick   Lambda richiamata al tap.
 */
@Composable
fun ClickableLoginText(
    modifier: Modifier = Modifier,
    text: String = "Non hai un account? Registrati",
    onClick: () -> Unit,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium.copy(
            color = MaterialTheme.colorScheme.primary,
            fontSize = 14.sp,
            textDecoration = TextDecoration.Underline,
        ),
        modifier = modifier.clickable(onClick = onClick)
    )
}