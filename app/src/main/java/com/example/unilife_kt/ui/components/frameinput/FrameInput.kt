package com.example.unilife_kt.frameinput

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.google.relay.compose.RelayContainer
import com.google.relay.compose.RelayText
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Card
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.example.unilife_kt.data.entity.Category

import com.google.relay.compose.CrossAxisAlignment
import com.google.relay.compose.MainAxisAlignment
import com.google.relay.compose.RelayContainerArrangement
import com.google.relay.compose.RelayContainerScope
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.KeyboardType

import coil.compose.rememberAsyncImagePainter

/**
 * This composable was generated from the UI Package 'frame_input'.
 * Generated code; do not edit directly
 */
@Composable
fun FrameInput(
    modifier: Modifier = Modifier,
    textLabel: String = "",
    textInput: @Composable RelayContainerScope.() -> Unit = {}
) {
    TopLevel(modifier = modifier) {
        TextLabel {
            Text(
                textLabel = textLabel,
                modifier = Modifier.rowWeight(1.0f)
            )
        }
        FrameTextInput {
            TextInput(modifier = Modifier.rowWeight(1.0f)) {
                textInput()
            }
        }
    }
}

@Composable
fun DescriptionFrame(
    modifier: Modifier = Modifier,
    textLabel: String = "Descrizione",
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "Inserisci la descrizione…"
) {
    Column(
        modifier = modifier
            .requiredWidth(358.dp)
    ) {
        // Label in alto
        RelayText(
            content   = textLabel,
            fontSize  = 16.sp,
            color     = Color(0xFF121A2C),
            height    = 1.6.em,
            textAlign = TextAlign.Left,
            modifier  = Modifier
                .fillMaxWidth()
                .wrapContentHeight(align = Alignment.CenterVertically)
        )

        Spacer(Modifier.height(8.dp))

        // Box contenitore con stroke e padding
        RelayContainer(
            backgroundColor    = Color.White,
            mainAxisAlignment  = MainAxisAlignment.Start,
            crossAxisAlignment = CrossAxisAlignment.Start,
            arrangement        = RelayContainerArrangement.Row,
            padding            = PaddingValues(16.dp),  // padding aumentato
            itemSpacing        = 4.0,
            radius             = 12.0,
            strokeWidth        = 1.0,                  // bordo leggermente più spesso
            strokeColor        = Color(0xFF9EA1A8),
            modifier           = Modifier
                .requiredHeight(120.dp)                // altezza multilinea fissa
        ) {
            BasicTextField(
                value         = value,
                onValueChange = onValueChange,
                textStyle     = TextStyle(
                    color      = Color(0xFF333333),
                    fontSize   = 14.sp,
                    lineHeight = 18.sp
                ),
                modifier = Modifier
                    .fillMaxSize()
            ) { inner ->
                if (value.isEmpty()) {
                    RelayText(
                        content   = placeholder,
                        fontSize  = 14.sp,
                        color     = Color(0xFF9EA1A8),
                        height    = 1.25.em,
                        textAlign = TextAlign.Left,
                        modifier  = Modifier.fillMaxSize()
                    )
                }
                inner()
            }
        }
    }
}

@Composable
fun Text(
    textLabel: String,
    modifier: Modifier = Modifier
) {
    RelayText(
        content = textLabel,
        fontSize = 16.0.sp,
        color = Color(
            alpha = 255,
            red = 18,
            green = 26,
            blue = 44
        ),
        height = 1.6.em,
        textAlign = TextAlign.Left,
        maxLines = -1,
        modifier = modifier.fillMaxWidth(1.0f).wrapContentHeight(
            align = Alignment.CenterVertically,
            unbounded = true
        )
    )
}

@Composable
fun TextLabel(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        arrangement = RelayContainerArrangement.Row,
        itemSpacing = 4.0,
        clipToParent = false,
        content = content,
        modifier = modifier.height(IntrinsicSize.Min).requiredWidth(358.0.dp)
    )
}

@Composable
fun TextInput(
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
        arrangement = RelayContainerArrangement.Row,
        padding = PaddingValues(
            start = 12.0.dp,
            top = 4.0.dp,
            end = 12.0.dp,
            bottom = 4.0.dp
        ),
        itemSpacing = 4.0,
        clipToParent = false,
        radius = 12.0,
        strokeWidth = 1.0,
        strokeColor = Color(
            alpha = 255,
            red = 158,
            green = 161,
            blue = 168
        ),
        content = content,
        modifier = modifier.fillMaxWidth(1.0f).requiredHeight(48.0.dp)
    )
}

@Composable
fun FrameTextInput(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        itemSpacing = 4.0,
        clipToParent = false,
        content = content,
        modifier = modifier.requiredWidth(358.0.dp)
    )
}

@Composable
fun TopLevel(
    modifier: Modifier = Modifier,
    content: @Composable RelayContainerScope.() -> Unit
) {
    RelayContainer(
        backgroundColor = Color(
            alpha = 0,
            red = 255,
            green = 255,
            blue = 255
        ),
        mainAxisAlignment = MainAxisAlignment.Start,
        crossAxisAlignment = CrossAxisAlignment.Start,
        content = content,
        modifier = modifier.width(IntrinsicSize.Min)
    )
}


@Composable
fun PhotoPickerField(
    modifier: Modifier = Modifier,
    label: String = "Scegli una foto",
    value: Uri?,
    onValueChange: (Uri?) -> Unit
) {
    // launcher per aprire la galleria
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        onValueChange(uri)
    }

    Column(
        modifier = modifier
            .requiredWidth(358.dp)   // allineato agli altri campi
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(bottom = 4.dp),
            fontSize = 16.sp
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()       // riempie i 358dp
                .height(180.dp)       // stessa altezza “come prima”
                .clickable { launcher.launch("image/*") },
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            if (value != null) {
                Image(
                    painter           = rememberAsyncImagePainter(value),
                    contentDescription = null,
                    contentScale     = ContentScale.Crop,
                    modifier         = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier         = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text     = "Tocca per caricare una foto",
                        color    = Color(0xFF9EA1A8),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}



@Composable
fun CategoryDropdown(
    categories: List<Category>,
    selected: Category?,
    onSelect: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val displayText = selected?.Descrizione ?: "Seleziona categoria"

    Box(modifier = modifier.requiredWidth(358.dp)) {
        // Spostiamo il clickable qui
        OutlinedTextField(
            value = displayText,
            onValueChange = { /* read only */ },
            readOnly = true,
            label = { Text("Categoria") },
            trailingIcon = {
                /*
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Apri menu"
                )

                 */
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.requiredWidth(358.dp)
        ) {
            categories.forEach { cat ->
                DropdownMenuItem(
                    text = { Text(cat.Descrizione) },
                    onClick = {
                        onSelect(cat)
                        expanded = false
                    }
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryExposedDropdown(
    categories: List<Category>,
    selected: Category?,
    onSelect: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    // testo mostrato nel campo quando non c'è selezione
    val displayText = selected?.Descrizione ?: "Seleziona categoria"

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.width(358.dp)      // stessa larghezza degli altri campi
    ) {
        // 1) TextField di ancoraggio
        TextField(
            value = displayText,
            onValueChange = { /* readOnly */ },
            readOnly = true,
            label = { Text("Categoria") },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = ExposedDropdownMenuDefaults.textFieldColors(
                // QUELLO CHE IMPORTA È QUESTO:
                focusedIndicatorColor = Color.Gray, // linea sottile quando è a fuoco
                unfocusedIndicatorColor = Color.LightGray,
                disabledIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .menuAnchor()  // obbligatorio per collegare menu
                .fillMaxWidth()
        )

        // 2) Il menu vero e proprio
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            categories.forEach { cat ->
                DropdownMenuItem(
                    text = { Text(cat.Descrizione) },
                    onClick = {
                        onSelect(cat)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

@Composable
fun NumberFrame(
    modifier: Modifier = Modifier,
    textLabel: String = "Numero",
    value: Int,
    onValueChange: (Int) -> Unit,
    placeholder: String = ""
) {
    // Manteniamo il testo internamente per poter filtrare solo cifre
    var text by remember { mutableStateOf(value.toString()) }

    Column(
        modifier = modifier.requiredWidth(358.dp)
    ) {
        // 1️⃣ Label sopra il campo
        RelayText(
            content   = textLabel,
            fontSize  = 16.sp,
            color     = Color(0xFF121A2C),
            height    = 1.6.em,
            textAlign = TextAlign.Left,
            modifier  = Modifier
                .fillMaxWidth()
                .wrapContentHeight(align = Alignment.CenterVertically)
        )

        Spacer(Modifier.height(4.dp))

        // 2️⃣ Il container con bordo e padding
        RelayContainer(
            backgroundColor    = Color.White,
            mainAxisAlignment  = MainAxisAlignment.Start,
            crossAxisAlignment = CrossAxisAlignment.Center,
            arrangement        = RelayContainerArrangement.Row,
            padding            = PaddingValues(12.dp),
            itemSpacing        = 4.0,
            radius             = 12.0,
            strokeWidth        = 1.0,
            strokeColor        = Color(0xFF9EA1A8),
            modifier           = Modifier
                .requiredHeight(48.dp)
        ) {
            BasicTextField(
                value = text,
                onValueChange = { input ->
                    // lasciamo passare solo cifre
                    val digits = input.filter { it.isDigit() }
                    text = digits
                    // se il parsing fallisce, restituiamo 0
                    onValueChange(digits.toIntOrNull() ?: 0)
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),
                textStyle = TextStyle(
                    color    = Color.Black,
                    fontSize = 14.sp
                ),
                modifier = Modifier
                    .fillMaxSize()
            ) { inner ->
                if (text.isEmpty() && placeholder.isNotEmpty()) {
                    RelayText(
                        content   = placeholder,
                        fontSize  = 14.sp,
                        color     = Color(0xFF9EA1A8),
                        height    = 1.25.em,
                        textAlign = TextAlign.Left,
                        modifier  = Modifier.fillMaxSize()
                    )
                }
                inner()
            }
        }
    }
}


@Composable
fun DateFrame(
    modifier: Modifier = Modifier,
    label: String,
    date: LocalDate?,
    placeholder: String = "",
    onDateChange: (LocalDate) -> Unit
) {
    val context = LocalContext.current
    // formato personalizzato
    val fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    // stato per mostrare il dialogo
    var showPicker by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        // Label sopra
        RelayText(
            content   = label,
            fontSize  = 16.sp,
            height    = 1.6.em,
            textAlign = TextAlign.Left,
            modifier  = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp)
                .wrapContentHeight(align = Alignment.CenterVertically)

        )

        Spacer(Modifier.height(8.dp))

        // Card cliccabile che mostra la data o placeholder
        Card(
            modifier  = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .padding(start = 16.dp)
                .clickable { showPicker = true },

            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            RelayText(
                content   = date?.format(fmt) ?: placeholder,
                fontSize  = 14.sp,
                height    = 1.25.em,
                textAlign = TextAlign.Start,
                modifier  = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 14.dp)
            )
        }

        // DataPickerDialog Android nativo
        if (showPicker) {
            val init = date ?: LocalDate.now()
            DatePickerDialog(
                context,
                { _, year, month, dayOfMonth ->
                    onDateChange(LocalDate.of(year, month + 1, dayOfMonth))
                    showPicker = false
                },
                init.year, init.monthValue - 1, init.dayOfMonth
            ).apply {
                setOnCancelListener { showPicker = false }
            }.show()
        }
    }
}
