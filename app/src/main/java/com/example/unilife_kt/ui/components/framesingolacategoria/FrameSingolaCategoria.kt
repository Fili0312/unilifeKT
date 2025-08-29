package com.example.unilife_kt.framesingolacategoria

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.wrapContentHeight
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
import com.google.relay.compose.EmptyPainter
import com.google.relay.compose.MainAxisAlignment
import com.google.relay.compose.RelayContainer
import com.google.relay.compose.RelayContainerArrangement
import com.google.relay.compose.RelayContainerScope
import com.google.relay.compose.RelayImage
import com.google.relay.compose.RelayText
import com.google.relay.compose.relayDropShadow
import com.google.relay.compose.tappable

/**
 * This composable was generated from the UI Package 'frame_singola_categoria'.
 * Generated code; do not edit directly
 */
@Composable
fun FrameSingolaCategoria(
    modifier: Modifier = Modifier,
    testoCategoria: String = "",
    iconaCategoria: Painter = EmptyPainter(),
    clickCategoria: () -> Unit = {}
) {
    TopLevel(
        clickCategoria = clickCategoria,
        modifier = modifier
    ) {
        Class123 {
            IcDiscoScuro1(
                iconaCategoria = iconaCategoria,
                modifier = Modifier.rowWeight(1.0f)
            )
        }
        Discoteca(testoCategoria = testoCategoria)
    }
}

@Preview(widthDp = 160, heightDp = 60)
@Composable
private fun FrameSingolaCategoriaPreview() {
    MaterialTheme {
        FrameSingolaCategoria(
            clickCategoria = {},
            testoCategoria = "Discoteca",
            iconaCategoria = painterResource(R.drawable.frame_singola_categoria_ic_disco_scuro_1)
        )
    }
}

@Composable
fun IcDiscoScuro1(
    iconaCategoria: Painter,
    modifier: Modifier = Modifier
) {
    RelayImage(
        image = iconaCategoria,
        contentScale = ContentScale.Crop,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(38.0.dp)
    )
}

@Composable
fun Class123(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        backgroundColor = Color(
            alpha = 255,
            red = 255,
            green = 255,
            blue = 255
        ),
        padding = PaddingValues(all = 8.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.requiredWidth(55.0.dp).requiredHeight(54.0.dp).relayDropShadow(
            color = Color(
                alpha = 63,
                red = 0,
                green = 0,
                blue = 0
            ),
            borderRadius = 100.0.dp,
            blur = 4.0.dp,
            offsetX = 0.0.dp,
            offsetY = 4.0.dp,
            spread = 0.0.dp
        )
    )
}

@Composable
fun Discoteca(
    testoCategoria: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = testoCategoria,
        fontSize = 18.0.sp,
        fontFamily = afacad,
        color = Color(
            alpha = 255,
            red = 255,
            green = 255,
            blue = 255
        ),
        letterSpacing = -0.48.sp,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(500.0.toInt()),
        modifier = modifier.wrapContentHeight(
            align = Alignment.CenterVertically,
            unbounded = true
        )
    )
}

@Composable
fun TopLevel(
    clickCategoria: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        backgroundColor = Color(
            alpha = 114,
            red = 255,
            green = 255,
            blue = 255
        ),
        mainAxisAlignment = MainAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 0.0.dp,
            top = 3.0.dp,
            end = 10.0.dp,
            bottom = 3.0.dp
        ),
        itemSpacing = 5.0,
        radius = 32.0,
        content = content,
        modifier = modifier.tappable(onTap = clickCategoria).height(IntrinsicSize.Min)
    )
}
