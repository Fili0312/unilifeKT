package com.example.unilife_kt.framesingoloevento

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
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
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.unilife_kt.R
import com.google.relay.compose.CrossAxisAlignment
import com.google.relay.compose.EmptyPainter
import com.google.relay.compose.MainAxisAlignment
import com.google.relay.compose.RelayContainer
import com.google.relay.compose.RelayContainerArrangement
import com.google.relay.compose.RelayContainerScope
import com.google.relay.compose.RelayImage
import com.google.relay.compose.RelayText
import com.google.relay.compose.RelayVector
import com.google.relay.compose.relayDropShadow
import com.google.relay.compose.tappable

/**
 * This composable was generated from the UI Package 'frame_singolo_evento'.
 * Generated code; do not edit directly
 */
@Composable
fun FrameSingoloEvento(
    modifier: Modifier = Modifier,
    eventImage: Painter = EmptyPainter(),
    testoRigaEvento1: String = "",
    testoRigaEvento2: String = "",
    testoRigaEvento3: String = "",
    clickEvent: () -> Unit = {}
) {
    TopLevel(
        clickEvent = clickEvent,
        modifier = modifier
    ) {
        FrameImage(modifier = Modifier.rowWeight(1.0f)) {
            ImageEvent(eventImage = eventImage)
        }
        FrameDescription(modifier = Modifier.rowWeight(1.0f)) {
            TestoRigaEvento1(
                testoRigaEvento1 = testoRigaEvento1,
                modifier = Modifier.rowWeight(1.0f)
            )
            TestoRigaEvento2(
                testoRigaEvento2 = testoRigaEvento2,
                modifier = Modifier.rowWeight(1.0f)
            )
            Frame7(modifier = Modifier.rowWeight(1.0f)) {
                MapPin {
                    Icon(
                        modifier = Modifier.boxAlign(
                            alignment = Alignment.TopStart,
                            offset = DpOffset(
                                x = -0.75.dp,
                                y = -0.708343505859375.dp
                            )
                        ).rowWeight(1.0f).columnWeight(1.0f)
                    )
                }
                TestoRigaEvento3(testoRigaEvento3 = testoRigaEvento3)
            }
        }
    }
}

@Preview(widthDp = 170, heightDp = 254)
@Composable
private fun FrameSingoloEventoPreview() {
    MaterialTheme {
        RelayContainer {
            FrameSingoloEvento(
                clickEvent = {},
                eventImage = painterResource(R.drawable.frame_singolo_evento_image_event),
                testoRigaEvento1 = "MER 12 APR - 22:30",
                testoRigaEvento2 = "MERCOLEDI 16 APRILE....",
                testoRigaEvento3 = "LA PLAZA",
                modifier = Modifier.rowWeight(1.0f)
            )
        }
    }
}

@Composable
fun ImageEvent(
    eventImage: Painter,
    modifier: Modifier = Modifier
) {
    RelayImage(
        image = eventImage,
        contentScale = ContentScale.Crop,
        modifier = modifier.requiredWidth(191.0.dp).requiredHeight(239.0.dp)
    )
}

@Composable
fun FrameImage(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        isStructured = false,
        radius = 32.0,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(179.0.dp)
    )
}

@Composable
fun TestoRigaEvento1(
    testoRigaEvento1: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = testoRigaEvento1,
        fontSize = 15.0.sp,
        fontFamily = afacad,
        color = Color(
            alpha = 255,
            red = 255,
            green = 106,
            blue = 0
        ),
        height = 1.6666667175292968.em,
        letterSpacing = -0.3.sp,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(700.0.toInt()),
        maxLines = -1,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(20.0.dp)
    )
}

@Composable
fun TestoRigaEvento2(
    testoRigaEvento2: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = testoRigaEvento2,
        fontSize = 15.0.sp,
        fontFamily = afacad,
        height = 1.6666667175292968.em,
        letterSpacing = -0.3.sp,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(700.0.toInt()),
        maxLines = -1,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(20.0.dp)
    )
}

@Composable
fun Icon(modifier: Modifier = Modifier) {
    RelayVector(
        vector = painterResource(R.drawable.frame_singolo_evento_icon),
        modifier = modifier.padding(
            paddingValues = PaddingValues(
                start = 2.125.dp,
                top = 0.708343505859375.dp,
                end = 2.125.dp,
                bottom = 0.7083234786987305.dp
            )
        ).fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}

@Composable
fun MapPin(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        isStructured = false,
        content = content,
        modifier = modifier.requiredWidth(17.0.dp).requiredHeight(17.0.dp)
    )
}

@Composable
fun TestoRigaEvento3(
    testoRigaEvento3: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = testoRigaEvento3,
        fontSize = 15.0.sp,
        fontFamily = afacad,
        color = Color(
            alpha = 255,
            red = 255,
            green = 106,
            blue = 0
        ),
        height = 1.6666667175292968.em,
        letterSpacing = -0.3.sp,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(700.0.toInt()),
        modifier = modifier
    )
}

@Composable
fun Frame7(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        itemSpacing = 10.0,
        clipToParent = false,
        content = content,
        modifier = modifier.height(IntrinsicSize.Min).fillMaxWidth(1.0f)
    )
}

@Composable
fun FrameDescription(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        padding = PaddingValues(
            start = 10.0.dp,
            top = 0.0.dp,
            end = 10.0.dp,
            bottom = 0.0.dp
        ),
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(75.0.dp)
    )
}

@Composable
fun TopLevel(
    clickEvent: () -> Unit,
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
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        radius = 32.0,
        content = content,
        modifier = modifier.tappable(onTap = clickEvent).fillMaxWidth(1.0f).relayDropShadow(
            color = Color(
                alpha = 89,
                red = 0,
                green = 0,
                blue = 0
            ),
            borderRadius = 32.0.dp,
            blur = 4.0.dp,
            offsetX = 0.0.dp,
            offsetY = 4.0.dp,
            spread = 0.0.dp
        )
    )
}
