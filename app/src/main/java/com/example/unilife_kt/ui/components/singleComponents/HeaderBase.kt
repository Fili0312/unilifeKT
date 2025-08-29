package com.example.unilife_kt.ui.components.singleComponents

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun HeaderBase(
    modifier: Modifier = Modifier,
) {
    WaveBackground(modifier = modifier) {
        ActionBar()
    }
}
