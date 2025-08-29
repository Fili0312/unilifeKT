package com.example.unilife_kt.ui.screen.base

import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.getValue

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unilife_kt.data.entity.Event
import androidx.compose.ui.layout.ContentScale
import coil.compose.rememberAsyncImagePainter
import com.example.unilife_kt.ui.components.singleComponents.customShadow
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.draw.blur
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.unilife_kt.data.entity.Category
import com.example.unilife_kt.data.entity.SlotService
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.frameinput.FrameInput
import com.example.unilife_kt.ui.composeNavigation.Screen
import com.example.unilife_kt.viewmodel.HomeBaseViewModel
import com.example.unilife_kt.viewmodel.ReservationViewModel

@Composable
fun EventView(
    navController: NavController,
    modifier: Modifier = Modifier,
    event: Event,
    user: User,
    category: Category?,
    slotService: List<SlotService>,
) {
    val homeBaseVM = viewModel<HomeBaseViewModel>()
    val reservationVM = viewModel<ReservationViewModel>()



    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        item {
            EventImageSection(
                event        = event,
                onBackClick  = { navController.popBackStack() }   // ← lambda esplicita
            )
        }
        item { Spacer(Modifier.height(28.dp)) }
        item { EventTitleSection(event = event, category = category) }
        item { Spacer(Modifier.height(16.dp)) }
        item { EventDescriptionSection(event = event) }

        if (!slotService.isEmpty()){
            item { SignUpLabelSection() }
            item { SignUpFormSection(user = user, slotId = slotService.get(0).idSlot , viewModel = reservationVM, navController, event.id) }
        }else{
            item { Spacer(Modifier.height(30.dp)) }
        }

    }

}

// 1) L’immagine grande in cima
@Composable
private fun EventImageSection(
    event: Event,
    onBackClick: () -> Unit = { }             // callback nav
) {
    val painter = rememberAsyncImagePainter(event.logo)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .requiredHeight(300.dp)
            .customShadow(
                color = Color.Black,
                alpha = 0.30f,
                borderRadius = 30.dp,
                shadowRadius = 30.dp,
                offsetX = 0.dp,
                offsetY = 12.dp
            )
            .clip(RoundedCornerShape(bottomStart = 15.dp, bottomEnd = 15.dp))
            .background(Color.LightGray)
    ) {

        /* Sfondo sfocato */
        Image(
            painter = painter,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .blur(20.dp)
        )

        /* Immagine nitida centrata */
        Image(
            painter = painter,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.matchParentSize()
        )

        /* Pulsante back in alto a sinistra */
        BackButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(
                    vertical = 38.dp,
                    horizontal = 24.dp
                )                 // margine dai bordi
        )
    }
}

// bottone torna indietro
@Composable
fun BackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    background: Color = Color.White,
    iconTint: Color = Color(0xFFFF886F)          // arancione design
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(background)
            .customShadow(
                color = Color.Gray,
                alpha = 0.30f,
                borderRadius = 15.dp,
                shadowRadius = 15.dp,
                offsetX = 0.dp,
                offsetY = 12.dp
            )
    ) {
        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = "Indietro",
            tint = iconTint
        )
    }
}

// 2) Titolo, via e data
@Composable
private fun EventTitleSection(
    event: Event,
    category: Category?
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .requiredHeight(123.dp)
            .padding(horizontal = 12.dp)
    ) {
        Column {
            Text(text = category?.Descrizione.orEmpty(), color = Color.Gray, fontSize = 22.sp)
            Spacer(Modifier.height(4.dp))
            Text(text = event.name, style = TextStyle(fontSize = 32.sp, fontWeight = FontWeight.Bold))
            Spacer(Modifier.height(4.dp))
            Text(text = event.dataInizio.toCustomDateTime(), color = Color(0xFFFF6A00), fontWeight = FontWeight.Medium, fontSize = 22.sp)
        }
        // se vuoi un’icona o avatar in overlay, mettila qui con align()
    }
}

// 3) Descrizione
@Composable
private fun EventDescriptionSection(event: Event) {
    Text(
        text = event.description,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        color = Color.Black,
        fontSize = 20.sp
    )
}

// 4) Label “INSERISCITI IN LISTA”
@Composable
private fun SignUpLabelSection() {
    Text(
        text = "INSERISCITI IN LISTA",
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
    )
}

// 5) Il form vero e proprio
@Composable
private fun SignUpFormSection(
    user: User,
    slotId: Int,
    viewModel: ReservationViewModel,
    navController: NavController,
    idEvent: Int
) {
    val status by viewModel.status.observeAsState(initial = null)
    val error  by viewModel.error.observeAsState(initial = null)

    Column(modifier = Modifier.padding(16.dp)) {
        // esempio di FrameInput pre-riempito con user.email
        FrameInput(
            textLabel = "Email",
            textInput = {
                BasicTextField(
                    value = user.email,
                    onValueChange = { /* gestisci l’input */ },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        )
        Spacer(Modifier.height(16.dp))
        FrameInput(
            textLabel = "Nome",
            textInput = {
                BasicTextField(
                    value = user.name,
                    onValueChange = { /* gestisci l’input */ },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        )
        Spacer(Modifier.height(16.dp))
        FrameInput(
            textLabel = "Cognome",
            textInput = {
                BasicTextField(
                    value = user.surname,
                    onValueChange = { /* gestisci l’input */ },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        )


        Spacer(Modifier.height(24.dp))

        Button(

            onClick = {
                viewModel.makeReservation(user.id.toString(), slotId, idEvent)
                println("lo stato del viewmodel " + status)

            },

            modifier = Modifier.align(Alignment.End),

            ) {
            Text("Invia")
        }
        status?.let { code->
            viewModel.clearStatus()
            navController.navigate(
                Screen.AllReservationView.route
            )
        }
        error?.let {err->
            if (err.contains("409")){
                Text("Errore: Risulta gia una prenotazione per  ${user.name}", color = Color.Red)
            }
        }

        Spacer(Modifier.height(50.dp))
    }
}


