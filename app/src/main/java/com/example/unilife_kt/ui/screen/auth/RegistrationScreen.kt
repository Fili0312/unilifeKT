package com.example.unilife_kt.ui.screen.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.unilife_kt.frameinput.FrameInput
import com.example.unilife_kt.formpage.FormPage
import com.example.unilife_kt.ui.composeNavigation.Screen
import com.example.unilife_kt.viewmodel.RegistrationViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    navController: NavController,
    registrationViewModel: RegistrationViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    // States for form fields
    var nome by remember { mutableStateOf("") }
    var cognome by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Scaffold state for Snackbars
    val snackbarHostState = remember { SnackbarHostState() }

    // Observe ViewModel state
    val registrationResult by registrationViewModel.registrationResult.collectAsState()
    val registerError by registrationViewModel.registerError.collectAsState()

    // Handle navigation and snackbars on result
    LaunchedEffect(registrationResult) {
        registrationResult?.let { resp ->
            if (resp.response == 1) {
                snackbarHostState.showSnackbar(
                    message = "Registrazione avvenuta con successo, esegui il login"
                )
                navController.navigate(Screen.LoginScreen.route) {
                    popUpTo(Screen.RegisterScreen.route) { inclusive = true }
                }
            } else {
                snackbarHostState.showSnackbar(resp.message)
            }
            registrationViewModel.clearRegistrationResult()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        FormPage(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            titleText = "Registrati",
            forgotText = "Hai già un account?",
            forgotButton = {
                navController.navigate(Screen.LoginScreen.route)
            },
            backButton = {
                navController.popBackStack()
            },
            submitButton = {
                registrationViewModel.registerUser(
                    nome = nome,
                    cognome = cognome,
                    username = username,
                    email = email,
                    password = password
                )
            },
            submitButtonText = "Registrati",
            frameInputs = {
                FrameInput(textLabel = "Nome") {
                    BasicTextField(
                        value = nome,
                        onValueChange = { nome = it },
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                FrameInput(textLabel = "Cognome") {
                    BasicTextField(
                        value = cognome,
                        onValueChange = { cognome = it },
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                FrameInput(textLabel = "Username") {
                    BasicTextField(
                        value = username,
                        onValueChange = { username = it },
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                FrameInput(textLabel = "Email") {
                    BasicTextField(
                        value = email,
                        onValueChange = { email = it },
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                FrameInput(textLabel = "Password") {
                    BasicTextField(
                        value = password,
                        onValueChange = { password = it },
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        )

        // Generic error text (e.g. network)
        registerError?.let { message ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Text(text = message, color = Color.Red)
            }
        }
    }
}