package com.example.test2.ui.screen.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.test2.R
import com.example.test2.viewmodel.HomeViewModel
import com.example.test2.homescreenfigma.HomeScreenFigma
import com.example.test2.framesingolacategoria.FrameSingolaCategoria
import com.example.test2.framesingoloevento.FrameSingoloEvento
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.test2.framesingoloevento.TestoRigaEvento1

val afacad = FontFamily(Font(R.font.relay_afacad_bold))

@Composable
fun HomeScreen(homeViewModel: HomeViewModel = viewModel()) {
    val categories by homeViewModel.categories.collectAsState()
    val events by homeViewModel.events.collectAsState()

    LaunchedEffect(Unit) {
        homeViewModel.loadCategories()
        homeViewModel.loadEvents()
    }

    HomeScreenFigma(
        clickCerca = {},
        clickPrenotazioni = {},
        clickHome = {},
        clickMappa = {},
        clickProfile = {},
        categoriaContent = {
            categories.forEach { category ->
                category.name.uppercase().length
                category.photo?.let { bitmap ->
                    FrameSingolaCategoria(
                        testoCategoria = category.name,
                        iconaCategoria = BitmapPainter(bitmap.asImageBitmap()),
                        modifier = Modifier
                            .wrapContentWidth()
                            .wrapContentHeight()
                            .padding(end = 8.dp),

                        clickCategoria = {}
                    )
                }

            }

        },
        eventoContent = {
            events.forEach { event ->
                FrameSingoloEvento(
                    eventImage = BitmapPainter(event.logo.asImageBitmap()),
                    testoRigaEvento1 = event.name.uppercase(),
                    testoRigaEvento2 = event.dataInizio.uppercase(),
                    testoRigaEvento3 = event.via.uppercase(),
                    clickEvent = {}
                )

            }
        }
    )
}
