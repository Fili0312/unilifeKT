package com.example.unilife_kt.ui.components.framesingolacategoria

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unilife_kt.R
import com.google.relay.compose.*

@Composable
fun FrameSingolaCategoriaSelected(
    testo: String,
    icona: Painter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    /* ---------- chip “selezionato” ---------- */
    RelayContainer(
        backgroundColor   = Color.White.copy(alpha = .40f),
        radius            = 32.0,
        arrangement       = RelayContainerArrangement.Row,
        mainAxisAlignment = MainAxisAlignment.SpaceBetween,
        padding           = PaddingValues(
            start  = 11.dp,
            top    = 3.dp,
            end    = 0.dp,
            bottom = 3.dp
        ),
        itemSpacing = 6.0,    // respiro testo-bubble
        modifier = modifier
            .height(IntrinsicSize.Min)
            .tappable(onTap = onClick)
    ) {

        /* ---------- testo categoria ---------- */
        RelayText(
            content    = testo,
            fontSize   = 16.sp,
            fontWeight = FontWeight.Medium,
            color      = Color.White,
            textAlign  = TextAlign.Left,
            modifier = Modifier.wrapContentHeight(
                align     = Alignment.CenterVertically,
                unbounded = true
            )
        )

        /* ---------- bubble icona ---------- */
        RelayContainer(
            backgroundColor = Color.White,
            radius          = 100.0,
            padding         = PaddingValues(8.dp),
            modifier = Modifier
                .size(width = 55.dp, height = 54.dp)
                .relayDropShadow(
                    color        = Color(0x3F000000),
                    borderRadius = 100.dp,
                    blur         = 4.dp,
                    offsetX      = 0.dp,
                    offsetY      = 4.dp
                )
        ) {
            RelayImage(
                image        = icona,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .requiredHeight(38.dp)
            )
        }
    }
}

/* ----------------------- anteprima ----------------------- */
@Preview(widthDp = 160, heightDp = 60)
@Composable
private fun FrameSingolaCategoriaSelectedPreview() {
    MaterialTheme {
        FrameSingolaCategoriaSelected(
            testo   = "SAGRA",
            icona   = painterResource(R.drawable.frame_singola_categoria_ic_disco_scuro_1),
            onClick = {}
        )
    }
}
