package com.example.unilife_kt.ui.screen.moderator

import android.content.Context
import android.util.Base64
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.unilife_kt.R
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.data.entity.requests.EventRequest
import com.example.unilife_kt.frameinput.DescriptionFrame
import com.example.unilife_kt.frameinput.FrameInput
import com.example.unilife_kt.homescreenfigma.afacad
import com.example.unilife_kt.ui.components.singleComponents.GradientButton
import com.example.unilife_kt.frameinput.PhotoPickerField
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unilife_kt.data.entity.Category
import com.example.unilife_kt.frameinput.CategoryExposedDropdown
import com.example.unilife_kt.frameinput.DateFrame
import com.example.unilife_kt.frameinput.NumberFrame
import com.example.unilife_kt.viewmodel.HomeGestoreViewModel
import java.time.LocalDate
import java.time.LocalDateTime

@Composable
fun CreateEventView(
    navController: NavController,
    user: User?
) {
    val viewModel: HomeGestoreViewModel = viewModel()
    val context = LocalContext.current
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var nameEvent by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    val createResp by viewModel.createResponse.collectAsState()
    var nameService by remember { mutableStateOf("") }
    var numberService by remember { mutableStateOf<Int>(0) }
    val categorie by viewModel.categories.collectAsState()
    var dataInizio by remember { mutableStateOf<LocalDateTime?>(null) }
    var dataFine   by remember { mutableStateOf<LocalDateTime?>(null) }
    var selectedCat by remember { mutableStateOf<Category?>(null) }

    LaunchedEffect(Unit) {
        if (user?.ruolo == "base"){
            viewModel.getFilteredCategories()
        }else{
            viewModel.getCategories()
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState()),  // ← un solo scroll
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.Top
    ) {
        // ① Header
        CreateEventHeader(
            borderRadius = 24.dp,
            modifier     = Modifier
                .fillMaxWidth()
        ) {
            BackButton(onClick = { navController.popBackStack() })
            Spacer(modifier = Modifier.width(48.dp))
            Text(
                text       = "CREAZIONE EVENTO",
                color      = Color.White,
                fontSize   = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = afacad
            )
        }

        Spacer(Modifier.height(24.dp))

        // ② Titolo section


        Spacer(Modifier.height(16.dp))

        // ③ Campi del form
        FrameInput(
            textLabel = "Nome Evento"
        ) {
            BasicTextField(
                value         = nameEvent,
                onValueChange = { nameEvent = it },
                textStyle     = TextStyle.Default.copy(color = Color.Black),
                singleLine    = true,
                modifier      = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(10.dp))

        DescriptionFrame(
            textLabel     = "Descrizione",
            value         = description,
            onValueChange = { description = it }
        )

        Spacer(Modifier.height(10.dp))

        FrameInput(
            textLabel = "Indirizzo"
        ) {
            BasicTextField(
                value         = address,
                onValueChange = { address = it },
                textStyle     = TextStyle.Default.copy(color = Color.Black),
                singleLine    = true,
                modifier      = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(10.dp))


        CategoryExposedDropdown(
            categories = categorie,
            selected   = selectedCat,
            onSelect   = { selectedCat = it },
            modifier   = Modifier.padding(vertical = 4.dp)
        )

        Spacer(Modifier.height(10.dp))

        FrameInput(
            textLabel = "Nome Servizio"
        ) {
            BasicTextField(
                value         = nameService,
                onValueChange = { nameService = it },
                textStyle     = TextStyle.Default.copy(color = Color.Black),
                singleLine    = true,
                modifier      = Modifier.fillMaxWidth()
            )
        }

        Spacer(Modifier.height(10.dp))

        NumberFrame(
            textLabel     = "Numero Servizi",
            value         = numberService,
            onValueChange = { numberService = it },
            placeholder   = "0"
        )

        PhotoPickerField(
            value         = photoUri,
            onValueChange = { photoUri = it },
            modifier      = Modifier.padding(vertical = 10.dp)
        )

        Spacer(Modifier.height(24.dp))
        DateTimeFrame(
            label       = "Data e Ora Inizio",
            dateTime    = dataInizio,
            placeholder = "Seleziona data e ora inizio",
            onDateTimeChange = { dataInizio = it }
        )

        Spacer(Modifier.height(16.dp))

        DateTimeFrame(
            label       = "Data e Ora Fine",
            dateTime    = dataFine,
            placeholder = "Seleziona data e ora fine",
            onDateTimeChange = { dataFine = it }
        )
        // ④ Pulsante finale
        val base64Photo = photoUri?.toBase64(context) ?: ""
        Spacer(Modifier.height(16.dp))
        GradientButton(

            text    = "Crea",
            onClick = {
                // costruisco l’EventRequest
                if (nameService.isEmpty()){
                    nameService = "ingresso senza lista"
                }
                val eventReq = EventRequest(
                    name         = nameEvent,
                    description  = description,
                    via          = address,
                    codCategory  = selectedCat?.CodCategoria ?: 0,
                    nameService  = nameService.toString(),
                    numService   = numberService.toInt() ,
                    dateStart = dataInizio.toString(),
                    dateEnd = dataFine.toString(),
                    photo        = base64Photo,
                    utente       = user?.id.orEmpty(),

                )
                viewModel.createEvent(eventReq)

            },
            modifier = Modifier
        )
        LaunchedEffect(createResp) {
            createResp?.let { resp ->
                if (resp.response == 1) {
                    // 1) resetto i campi
                    nameEvent     = ""
                    description   = ""
                    address       = ""
                    selectedCat   = null
                    nameService   = ""
                    numberService = 0
                    photoUri      = null

                    Toast
                        .makeText(context, "Evento creato con successo", Toast.LENGTH_LONG)
                        .show()
                } else {
                    Toast
                        .makeText(context, "Errore: ${resp.message}", Toast.LENGTH_LONG)
                        .show()
                }
            }
        }


        Spacer(Modifier.height(50.dp))
    }
}

@Composable
private fun CreateEventHeader(
    borderRadius: Dp,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(
        bottomStart = borderRadius,
        bottomEnd   = borderRadius
    )

    Box(
        modifier = modifier
            .height(160.dp)
            .shadow(elevation = 16.dp, shape = shape)
            .clip(shape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFC4A1A),
                        Color(0xFFF7B733)
                    )
                ),
                shape = shape
            )
            .padding(start = 16.dp, top = 40.dp, end = 16.dp, bottom = 30.dp)
    ) {
        Row(
            modifier               = Modifier.fillMaxSize(),
            horizontalArrangement  = Arrangement.Start,
            verticalAlignment      = Alignment.CenterVertically
        ) {
            content()
        }
    }
}

@Composable
private fun BackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(width = 60.dp, height = 35.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(Color.White)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter           = painterResource(id = R.drawable.form_page_turn_back),
            contentDescription = "Indietro",
            tint              = Color(0xFFFF6A00),
            modifier          = Modifier.size(20.dp)
        )
    }
}



fun Uri.toBase64(context: Context): String {
    val bytes = context.contentResolver.openInputStream(this)
        ?.use { it.readBytes() }
        ?: return ""
    return Base64.encodeToString(bytes, Base64.NO_WRAP)
}

@Composable
fun DateTimeFrame(
    label: String,
    dateTime: LocalDateTime?,
    placeholder: String,
    onDateTimeChange: (LocalDateTime) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(text = label, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(6.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF5F5F5))
                .clickable {
                    // mostra DatePickerDialog
                    val now = LocalDateTime.now()
                    val datePicker = android.app.DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            // dopo aver scelto la data mostro anche il TimePicker
                            val timePicker = android.app.TimePickerDialog(
                                context,
                                { _, hourOfDay, minute ->
                                    val newDateTime = LocalDateTime.of(year, month + 1, dayOfMonth, hourOfDay, minute)
                                    onDateTimeChange(newDateTime)
                                },
                                now.hour,
                                now.minute,
                                true
                            )
                            timePicker.show()
                        },
                        now.year,
                        now.monthValue - 1,
                        now.dayOfMonth
                    )
                    datePicker.show()
                }
                .padding(12.dp)
        ) {
            Text(
                text = dateTime?.toString() ?: placeholder,
                color = if (dateTime == null) Color.Gray else Color.Black
            )
        }
    }
}
