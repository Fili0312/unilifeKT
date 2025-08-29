package com.example.unilife_kt.formpage

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.unilife_kt.R
import com.google.relay.compose.CrossAxisAlignment
import com.google.relay.compose.MainAxisAlignment
import com.google.relay.compose.RelayContainer
import com.google.relay.compose.RelayContainerArrangement
import com.google.relay.compose.RelayContainerScope
import com.google.relay.compose.RelayText
import com.google.relay.compose.RelayVector
import com.google.relay.compose.tappable

/**
 * This composable was generated from the UI Package 'form_page'.
 * Generated code; do not edit directly
 */
@Composable
fun FormPage(
    modifier: Modifier = Modifier,
    forgotText: String = "",
    titleText: String = "",
    submitButtonText: String = "",
    forgotButton: () -> Unit = {},
    backButton: () -> Unit = {},
    submitButton: () -> Unit = {},
    frameInputs: @Composable RelayContainerScope.() -> Unit = {}
) {
    TopLevel(modifier = modifier) {
        Header(modifier = Modifier.rowWeight(1.0f)) {
            Frame1299(backButton = backButton) {
                ArrowBack {
                    TurnBack(modifier = Modifier.rowWeight(1.0f).columnWeight(1.0f))
                }
            }
            Frame1298(modifier = Modifier.rowWeight(1.0f).columnWeight(1.0f)) {
                LoginTitle(
                    titleText = titleText,
                    modifier = Modifier.rowWeight(1.0f)
                )
            }
        }
        Frame1300 {
            frameInputs()
        }
        Content(modifier = Modifier.rowWeight(1.0f)) {
            Form(
                submitButton = submitButton,
                modifier = Modifier.rowWeight(1.0f)
            ) {
                LoginButton(modifier = Modifier.rowWeight(1.0f)) {
                    LoginLabelButton(submitButtonText = submitButtonText)
                }
            }
        }
        HaiDimenticatoLaPassword(
            forgotButton = forgotButton,
            forgotText = forgotText
        )
    }
}

@Preview(widthDp = 390, heightDp = 844)
@Composable
private fun FormPagePreview() {
    MaterialTheme {
        RelayContainer {
            FormPage(
                frameInputs = {},
                forgotText = "Hai dimenticato la password?",
                forgotButton = {},
                backButton = {},
                titleText = "Login ",
                submitButton = {},
                submitButtonText = "Log in",
                modifier = Modifier.rowWeight(1.0f).columnWeight(1.0f)
            )
        }
    }
}

@Composable
fun TurnBack(modifier: Modifier = Modifier) {
    RelayVector(
        vector = painterResource(R.drawable.form_page_turn_back),
        modifier = modifier.padding(
            paddingValues = PaddingValues(
                start = 3.333343505859375.dp,
                top = 3.3333330154418945.dp,
                end = 3.3333234786987305.dp,
                bottom = 3.333333969116211.dp
            )
        ).fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}

@Composable
fun ArrowBack(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        isStructured = false,
        clipToParent = false,
        content = content,
        modifier = modifier.requiredWidth(20.0.dp).requiredHeight(20.0.dp)
    )
}

@Composable
fun Frame1299(
    backButton: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.SpaceBetween,
        arrangement = RelayContainerArrangement.Row,
        clipToParent = false,
        content = content,
        modifier = modifier.tappable(onTap = backButton).requiredWidth(40.0.dp).requiredHeight(40.0.dp)
    )
}

@Composable
fun LoginTitle(
    titleText: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = titleText,
        fontSize = 24.0.sp,
        fontFamily = afacad,
        height = 1.0416666412353515.em,
        letterSpacing = -0.48.sp,
        fontWeight = FontWeight(700.0.toInt()),
        maxLines = -1,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(24.0.dp)
    )
}

@Composable
fun Frame1298(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        arrangement = RelayContainerArrangement.Row,
        itemSpacing = 4.0,
        clipToParent = false,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}

@Composable
fun Header(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.SpaceBetween,
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 8.0.dp,
            top = 0.0.dp,
            end = 48.0.dp,
            bottom = 0.0.dp
        ),
        clipToParent = false,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(60.0.dp)
    )
}

@Composable
fun Frame1300(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        padding = PaddingValues(all = 10.0.dp),
        itemSpacing = 10.0,
        content = content,
        modifier = modifier.width(IntrinsicSize.Min).widthIn(354.0.dp, Dp.Infinity).heightIn(141.0.dp, Dp.Infinity)
    )
}

@Composable
fun LoginLabelButton(
    submitButtonText: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = submitButtonText,
        fontSize = 16.0.sp,
        color = Color(
            alpha = 255,
            red = 255,
            green = 255,
            blue = 255
        ),
        height = 1.6.em,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(600.0.toInt()),
        modifier = modifier
    )
}

@Composable
fun LoginButton(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        backgroundColor = Color(
            alpha = 255,
            red = 255,
            green = 136,
            blue = 111
        ),
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 16.0.dp,
            top = 0.0.dp,
            end = 16.0.dp,
            bottom = 0.0.dp
        ),
        itemSpacing = 10.0,
        clipToParent = false,
        radius = 12.0,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(60.0.dp)
    )
}

@Composable
fun Form(
    submitButton: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.End,
        itemSpacing = 10.0,
        clipToParent = false,
        content = content,
        modifier = modifier.tappable(onTap = submitButton).fillMaxWidth(1.0f)
    )
}

@Composable
fun Content(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.End,
        padding = PaddingValues(
            start = 16.0.dp,
            top = 0.0.dp,
            end = 16.0.dp,
            bottom = 0.0.dp
        ),
        itemSpacing = 32.0,
        clipToParent = false,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f)
    )
}

@Composable
fun HaiDimenticatoLaPassword(
    forgotButton: () -> Unit,
    forgotText: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = forgotText,
        color = Color(
            alpha = 255,
            red = 18,
            green = 26,
            blue = 44
        ),
        height = 1.6.em,
        fontWeight = FontWeight(600.0.toInt()),
        maxLines = -1,
        modifier = modifier.tappable(onTap = forgotButton).requiredWidth(343.0.dp).requiredHeight(22.0.dp).wrapContentHeight(
            align = Alignment.CenterVertically,
            unbounded = true
        )
    )
}

@Composable
fun TopLevel(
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
        padding = PaddingValues(
            start = 0.0.dp,
            top = 44.0.dp,
            end = 0.0.dp,
            bottom = 40.0.dp
        ),
        itemSpacing = 24.0,
        clipToParent = false,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}
