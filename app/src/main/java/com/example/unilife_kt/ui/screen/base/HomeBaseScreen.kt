package com.example.unilife_kt.ui.screen.base


import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.google.relay.compose.CrossAxisAlignment
import com.google.relay.compose.MainAxisAlignment
import com.google.relay.compose.RelayContainer
import com.google.relay.compose.RelayContainerArrangement
import com.google.relay.compose.RelayContainerScope
import com.google.relay.compose.RelayImage
import com.google.relay.compose.RelayText
import com.google.relay.compose.RelayVector
import com.google.relay.compose.relayDropShadow
import com.google.relay.compose.tappable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.runtime.*
import com.example.unilife_kt.R
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import java.time.LocalDateTime
import java.util.Locale
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.framesingolacategoria.FrameSingolaCategoria
import com.example.unilife_kt.viewmodel.HomeBaseViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import java.time.format.DateTimeFormatter
import java.text.SimpleDateFormat
import java.util.*
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.unilife_kt.framesingoloevento.FrameSingoloEvento
import com.example.unilife_kt.homescreenfigma.afacad
import com.example.unilife_kt.homescreenfigma.shantellSans
import com.example.unilife_kt.ui.components.framesingolacategoria.FrameSingolaCategoriaSelected
import com.example.unilife_kt.ui.composeNavigation.Screen


@Composable
fun HomeBaseScreen(
    navController: NavController,
    user : User
){
    var selectedCat by remember { mutableStateOf<Int?>(null) }
    val viewModel: HomeBaseViewModel = viewModel()
    val context = LocalContext.current
    val categorie by viewModel.categories.collectAsState()
    val eventi by viewModel.filteredEvents.collectAsState()




    // Chiamata API all'avvio
    LaunchedEffect(Unit) {
        viewModel.getCategories()
        viewModel.getEvents()
    }

    HomeScreenFigma(
        modifier = Modifier.fillMaxSize(), // esempio di uso del Modifier
        borderRadius = 16.0,               // border radius generico
        borderRadiusFooter = 24.0,         // border radius del footer
        clickCerca = {
            // Azione da eseguire al click su "Cerca"
            println("Cerca cliccato")
        },
        clickPrenotazioni = {
            navController.navigate(Screen.AllReservationView.route)
        },
        clickHome = {
            // Navigazione alla home
        },
        clickMappa = {
            navController.navigate(Screen.CreateEventView.route)
        },
        clickProfile = {
            navController.navigate(Screen.ProfileBaseView.route)
        },
        eventoContent = {
            // Inserisci qui il contenuto dinamico degli eventi
            // ad esempio:

            eventi.forEach { evento ->

                val painter = rememberAsyncImagePainter(evento.logo)
                FrameSingoloEvento(
                    modifier = Modifier
                        .padding(8.dp)
                        .width(160.dp),
                    testoRigaEvento1 = evento.dataInizio.toCustomDate(),
                    testoRigaEvento2 = evento.name.uppercase(),
                    testoRigaEvento3 = evento.via.uppercase(),
                    eventImage = painter,
                    clickEvent = {
                        viewModel.selectEvent(evento)     // correttamente sul ViewModel
                        navController.navigate(Screen.EventView.route)
                    }

                )
                println(evento.logo)

            }
        },
        /*
        categoriaContent = {
            // Inserisci qui il contenuto dinamico delle categorie

            categorie.forEach { categoria ->
                val bytes = Base64.decode(categoria.Immagine, Base64.DEFAULT)
                val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                val imageBitmap = bitmap?.asImageBitmap()
                val painter = imageBitmap?.let { BitmapPainter(it) }


                FrameSingolaCategoria(
                    modifier = Modifier
                        .padding(8.dp)
                        .width(160.dp),
                    testoCategoria = categoria.Descrizione.uppercase(),

                    iconaCategoria = painter!!,
                    clickCategoria = {
                        println("Categoria cliccata: ${categoria.Descrizione}")
                    }
                )
                FrameSingolaCategoriaSelected(
                    testo = "DISCOTECA",
                    icona = painterResource(R.drawable.btn_star_big_on),
                    onClick = {
                        // toggle

                    },
                )
            }

        }
        */
        categoriaContent = {
            categorie.forEach { categoria ->

                val isSelected = selectedCat == categoria.CodCategoria
                val painter = rememberAsyncImagePainter(categoria.Immagine)
                if (isSelected) {
                    /* --- CHIP SELEZIONATO --- */
                    FrameSingolaCategoriaSelected(
                        testo  = categoria.Descrizione.uppercase(),
                        icona  = painter,
                        onClick = {         // secondo tap: deseleziona
                            selectedCat = null
                            viewModel.filterEvents(null)
                            println(categoria.Immagine)
                        },
                        modifier = Modifier
                            .padding(6.dp)
                            .width(170.dp)
                    )

                } else {
                    /* --- CHIP NORMALE --- */
                    val painter = rememberAsyncImagePainter(categoria.Immagine)
                    FrameSingolaCategoria(
                        testoCategoria = categoria.Descrizione.uppercase(),
                        iconaCategoria = painter,
                        clickCategoria = {   // primo tap: seleziona
                            selectedCat = categoria.CodCategoria
                            println(selectedCat)
                            viewModel.filterEvents(categoria.CodCategoria)
                            println(categoria.Immagine)
                            // qui, se serve, applica il filtro sugli eventi
                        },
                        modifier = Modifier
                            .padding(6.dp)
                            .width(170.dp)
                    )
                }
            }
        }

    )
}

fun String.toCustomDate(): String {
    val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
    val date = parser.parse(this) ?: return ""

    val giorno = SimpleDateFormat("E", Locale("it")).format(date)      // es: "ven"
    val giornoNumero = SimpleDateFormat("dd", Locale("it")).format(date) // es: "04"
    val mese = SimpleDateFormat("MMM", Locale("it")).format(date)     // es: "lug"

    return "${giorno.uppercase()}-${giornoNumero}-${mese.uppercase()}L"
}

fun String.toCustomDateTime(): AnnotatedString {
    // 1) Parsiamo la data ISO
    val dt = try {
        LocalDateTime.parse(this, DateTimeFormatter.ISO_DATE_TIME)
    } catch (_: Exception) {
        return AnnotatedString(this)
    }

    // 2) Formattiamo giorno-data e orario separatamente
    val dateFmt = DateTimeFormatter.ofPattern("E dd MMM", Locale("it"))
    val timeFmt = DateTimeFormatter.ofPattern("HH:mm", Locale("it"))

    val datePart = dt.format(dateFmt).uppercase(Locale("it"))  // "sab 05 lug"
    val timePart = dt.format(timeFmt)                          // "22:00"

    // 3) Costruiamo l’AnnotatedString
    return buildAnnotatedString {
        append(datePart)
        append(" ")
        withStyle(style = SpanStyle(color = Color.Gray)) {
            append("- $timePart")
        }
    }
}






@Composable
fun HomeScreenFigma(
    modifier: Modifier = Modifier,
    borderRadius: Double = 0.0,
    borderRadiusFooter: Double = 0.0,
    clickCerca: () -> Unit = {},
    clickPrenotazioni: () -> Unit = {},
    clickHome: () -> Unit = {},
    clickMappa: () -> Unit = {},
    clickProfile: () -> Unit = {},
    eventoContent: @Composable RelayContainerScope.() -> Unit = {},
    categoriaContent: @Composable RelayContainerScope.() -> Unit = {}
) {
    TopLevel(modifier = modifier) {
        Header(
            borderRadius = borderRadius,
            modifier = Modifier.rowWeight(1.0f)
        ) {
            LogoECerca(modifier = Modifier.rowWeight(1.0f)) {
                LogoUnilifeNoBackground1()
                UniLife()
                Frame {}
                Cerca(clickCerca = clickCerca) {
                    IcSearch1 {
                        Vector(modifier = Modifier.rowWeight(1.0f).columnWeight(1.0f))
                    }
                }
            }
            CategoryList(modifier = Modifier.rowWeight(1.0f)) {
                categoriaContent()
            }
        }
        Frame2(modifier = Modifier.rowWeight(1.0f)) {
            PROSSIMIEVENTI()
        }
        EventList(modifier = Modifier.rowWeight(1.0f).columnWeight(1.0f)) {
            eventoContent()
        }
        Sfumatura(
            borderRadiusFooter = borderRadiusFooter,
            modifier = Modifier.rowWeight(1.0f)
        ) {
            Prenotazioni {
                IcTicket(clickPrenotazioni = clickPrenotazioni)
            }
            Home {
                Class3(clickHome = clickHome)
            }
            Mappa {
                Class2(clickMappa = clickMappa)
            }
            Profile {
                Class9(clickProfile = clickProfile)
            }
        }
    }
}



@Composable
fun LogoUnilifeNoBackground1(modifier: Modifier = Modifier) {
    RelayImage(
        image = painterResource(R.drawable.home_screen_figma_logo_unilife_no_background_1),
        contentScale = ContentScale.Crop,
        modifier = modifier.requiredWidth(90.0.dp).requiredHeight(90.0.dp)
    )
}

@Composable
fun UniLife(modifier: Modifier = Modifier) {
    RelayText(
        content = "UniLife",
        fontSize = 36.0.sp,
        fontFamily = shantellSans,
        height = 0.6666666412353516.em,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(800.0.toInt()),
        maxLines = -1,
        modifier = modifier.requiredWidth(154.0.dp)
    )
}

@Composable
fun Frame(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        isStructured = false,
        content = content,
        modifier = modifier.requiredWidth(85.0.dp).requiredHeight(90.0.dp)
    )
}

@Composable
fun Vector(modifier: Modifier = Modifier) {
    RelayVector(
        vector = painterResource(R.drawable.home_screen_figma_vector),
        modifier = modifier.padding(
            paddingValues = PaddingValues(
                start = 4.09442138671875.dp,
                top = 4.094459533691406.dp,
                end = 3.937520980834961.dp,
                bottom = 3.937498092651367.dp
            )
        ).fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}

@Composable
fun IcSearch1(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        isStructured = false,
        content = content,
        modifier = modifier.requiredWidth(36.0.dp).requiredHeight(36.0.dp)
    )
}

@Composable
fun Cerca(
    clickCerca: () -> Unit,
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
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(all = 7.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.tappable(onTap = clickCerca).requiredWidth(50.0.dp).requiredHeight(50.0.dp).relayDropShadow(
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
fun LogoECerca(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        content = content,
        modifier = modifier.height(IntrinsicSize.Min).fillMaxWidth(1.0f)
    )
}

@Composable
fun CategoryList(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        scrollable = true,
        itemSpacing = 10.0,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(115.0.dp)
    )
}

@Composable
fun Header(
    borderRadius: Double,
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
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        padding = PaddingValues(
            start = 0.0.dp,
            top = 40.0.dp,
            end = 0.0.dp,
            bottom = 30.0.dp
        ),
        radius = borderRadius,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(244.0.dp).relayDropShadow(
            color = Color(
                alpha = 63,
                red = 0,
                green = 0,
                blue = 0
            ),
            borderRadius = borderRadius.dp,
            blur = 4.0.dp,
            offsetX = 0.0.dp,
            offsetY = 4.0.dp,
            spread = 0.0.dp
        )
    )
}

@Composable
fun PROSSIMIEVENTI(modifier: Modifier = Modifier) {
    RelayText(
        content = "PROSSIMI EVENTI",
        fontSize = 20.0.sp,
        fontFamily = afacad,
        color = Color(
            alpha = 255,
            red = 118,
            green = 118,
            blue = 118
        ),
        height = 1.25.em,
        letterSpacing = -0.4.sp,
        textAlign = TextAlign.Left,
        fontWeight = FontWeight(700.0.toInt()),
        modifier = modifier
    )
}

@Composable
fun Frame2(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 12.0.dp,
            top = 20.0.dp,
            end = 8.0.dp,
            bottom = 20.0.dp
        ),
        itemSpacing = 10.0,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(73.0.dp)
    )
}

@Composable
fun EventList(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        scrollable = true,
        itemSpacing = 10.0,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}

@Composable
fun IcTicket(
    clickPrenotazioni: () -> Unit,
    modifier: Modifier = Modifier
) {
    RelayVector(
        vector = painterResource(R.drawable.home_screen_figma_ic_ticket),
        modifier = modifier.tappable(onTap = clickPrenotazioni).requiredWidth(28.005569458007812.dp).requiredHeight(19.255468368530273.dp)
    )
}

@Composable
fun Prenotazioni(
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
        padding = PaddingValues(all = 7.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.requiredWidth(50.0.dp).requiredHeight(50.0.dp)
    )
}

@Composable
fun Class3(
    clickHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    RelayVector(
        vector = painterResource(R.drawable.home_screen_figma_3),
        modifier = modifier.tappable(onTap = clickHome).requiredWidth(25.0.dp).requiredHeight(25.0.dp)
    )
}

@Composable
fun Home(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        backgroundColor = Color(
            alpha = 255,
            red = 255,
            green = 106,
            blue = 0
        ),
        padding = PaddingValues(all = 7.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.requiredWidth(50.0.dp).requiredHeight(50.0.dp).relayDropShadow(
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
fun Class2(
    clickMappa: () -> Unit,
    modifier: Modifier = Modifier
) {
    RelayVector(
        vector = painterResource(R.drawable.ic_nuovo_evento),
        modifier = modifier.tappable(onTap = clickMappa).requiredWidth(19.98653221130371.dp).requiredHeight(24.952733993530273.dp)
    )
}

@Composable
fun Mappa(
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
        padding = PaddingValues(all = 7.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.requiredWidth(50.0.dp).requiredHeight(50.0.dp)
    )
}

@Composable
fun Class9(
    clickProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    RelayVector(
        vector = painterResource(R.drawable.home_screen_figma_9),
        modifier = modifier.tappable(onTap = clickProfile).requiredWidth(20.83754539489746.dp).requiredHeight(24.9846134185791.dp)
    )
}

@Composable
fun Profile(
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
        padding = PaddingValues(all = 7.0.dp),
        itemSpacing = 10.0,
        radius = 100.0,
        content = content,
        modifier = modifier.requiredWidth(50.0.dp).requiredHeight(50.0.dp)
    )
}

@Composable
fun Sfumatura(
    borderRadiusFooter: Double,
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
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 0.0.dp,
            top = 0.0.dp,
            end = 0.0.dp,
            bottom = 25.0.dp
        ),
        itemSpacing = 45.0,
        radius = borderRadiusFooter,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(112.0.dp).relayDropShadow(
            color = Color(
                alpha = 127,
                red = 0,
                green = 0,
                blue = 0
            ),
            borderRadius = borderRadiusFooter.dp,
            blur = 13.0.dp,
            offsetX = 0.0.dp,
            offsetY = 8.0.dp,
            spread = 11.0.dp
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
            red = 242,
            green = 242,
            blue = 242
        ),
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).fillMaxHeight(1.0f)
    )
}
