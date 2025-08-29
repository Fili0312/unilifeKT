package com.example.unilife_kt.ui.screen.auth

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.example.unilife_kt.formpage.FormPage
import com.example.unilife_kt.frameinput.FrameInput
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material3.Text

import com.example.unilife_kt.ui.composeNavigation.Screen
import com.example.unilife_kt.ui.components.singleComponents.ClickableLoginText
import com.example.unilife_kt.viewmodel.LoginViewModel

@Composable
fun SignInScreen(
    navController: NavController,
    onLoginClick: (String, String) -> Unit,
    loginViewModel: LoginViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val loginResult by loginViewModel.loginResult.collectAsState()
    val loginError by loginViewModel.loginError.collectAsState()


    LaunchedEffect(loginResult) {
        loginResult?.let { user->
            println(user.ruolo)
            when(user.ruolo){
                "base" -> navController.navigate(Screen.HomeBaseScreen.route)
                "gestore" -> navController.navigate(Screen.HomeModeratorScreen.route)
                "admin" -> navController.navigate(Screen.HomeAdminScreen.route)
                else -> {
                    Log.e("LOGIN", "Ruolo non riconosciuto: ${user.ruolo}")
                }

            }
            loginViewModel.reset()
        }
    }

    FormPage(
        titleText = "Login",
        forgotText = "Hai dimenticato la password?",
        forgotButton = { /* navigate */ },
        backButton = {
            navController.popBackStack()
        }
        ,
        submitButton = {
            onLoginClick(email, password)
        },
        submitButtonText = "Login", // 👈 ECCOLO!
        frameInputs = {
            FrameInput(
                textLabel = "Email",
                textInput = {
                    BasicTextField(
                        value = email,
                        onValueChange = { email = it },
                        textStyle = TextStyle.Default.copy(color = Color.Black),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            )
            FrameInput(
                textLabel = "Password",
                textInput = {
                    BasicTextField(
                        value = password,
                        onValueChange = { password = it },
                        textStyle = TextStyle.Default.copy(color = Color.Black),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

            )
            ClickableLoginText(onClick = {
                navController.navigate(Screen.RegisterScreen.route);
            })
            if (loginError != null) {
                Text(
                    text = loginError!!,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }


    )

}



