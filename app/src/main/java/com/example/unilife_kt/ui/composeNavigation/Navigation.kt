package com.example.unilife_kt.ui.composeNavigation

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.repository.InternalStorageManager
import com.example.unilife_kt.ui.screen.admin.HomeAdminScreen
import com.example.unilife_kt.ui.screen.auth.SignInScreen
import com.example.unilife_kt.ui.screen.auth.SignUpScreen
import com.example.unilife_kt.ui.screen.base.*
import com.example.unilife_kt.ui.screen.moderator.CreateEventView
import com.example.unilife_kt.ui.screen.moderator.HomeGestoreScreen
import com.example.unilife_kt.ui.screen.moderator.ProfileGestoreView
import com.example.unilife_kt.viewmodel.HomeBaseViewModel
import com.example.unilife_kt.viewmodel.LoginViewModel
import com.example.unilife_kt.viewmodel.RegistrationViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val loginViewModel: LoginViewModel = viewModel()
    val registrationViewModel: RegistrationViewModel = viewModel()
    val internalStorage = remember { InternalStorageManager() }
    // 1️⃣ Calcolo iniziale della partenza (sessione già presente)

    val isAuthenticated = remember { internalStorage.isAuthenticated(context) }
    val savedRole = remember { internalStorage.getValueByKey(context, "ruolo") }
    val initialScreen = remember(isAuthenticated, savedRole) {
        if (isAuthenticated) {
            when (savedRole) {
                "base"    -> Screen.HomeBaseScreen
                "gestore" -> Screen.HomeModeratorScreen
                "admin"   -> Screen.HomeAdminScreen
                else      -> Screen.LoginScreen
            }
        } else Screen.RegisterScreen
    }

    // 2️⃣ Stato dell'utente (null finché non autentico)
    var user by remember { mutableStateOf<User?>(null) }

    // 3️⃣ Se ho già token in storage, costruisco user
    LaunchedEffect(isAuthenticated) {
        if (isAuthenticated) {
            user = User(
                id              = internalStorage.getValueByKey(context, "id"),
                username        = internalStorage.getValueByKey(context, "username"),
                email           = internalStorage.getValueByKey(context, "email"),
                name            = internalStorage.getValueByKey(context, "name"),
                surname         = internalStorage.getValueByKey(context, "surname"),
                attivo = true,
                token           = internalStorage.getValueByKey(context, "token"),
                ruolo           = savedRole,
                phone           = ""
            )
        }
    }

    // 4️⃣ Osservo il risultato di login per salvare e navigare subito
    val loginResult by loginViewModel.loginResult.collectAsState()
    LaunchedEffect(loginResult) {
        loginResult?.let { result ->
            // — Salvo i singoli valori (meglio del file “grezzo”)
            internalStorage.saveValueByKey(context, "id",       result.id)
            internalStorage.saveValueByKey(context, "username", result.username)
            internalStorage.saveValueByKey(context, "email",    result.email)
            internalStorage.saveValueByKey(context, "name",     result.name)
            internalStorage.saveValueByKey(context, "surname",  result.surname)
            internalStorage.saveValueByKey(context, "ruolo",    result.ruolo)
            internalStorage.saveValueByKey(context, "token",    result.token)

            // — Aggiorno lo stato user
            user = User(
                id              = result.id,
                username        = result.username,
                email           = result.email,
                name            = result.name,
                surname         = result.surname,
                attivo          = true,
                token           = result.token,
                ruolo           = result.ruolo,
                ""
            )

            // — Eseguo la navigazione
            val dest = when (result.ruolo) {
                "base"    -> Screen.HomeBaseScreen.route
                "gestore" -> Screen.HomeModeratorScreen.route
                "admin"   -> Screen.HomeAdminScreen.route
                else      -> Screen.LoginScreen.route
            }
            navController.navigate(dest) {
                popUpTo(Screen.LoginScreen.route) { inclusive = true }
            }
        }
    }

    // 5️⃣ Il NavHost “pulito”
    NavHost(
        navController    = navController,
        startDestination = initialScreen.route
    ) {
        composable(Screen.RegisterScreen.route) {
            SignUpScreen(
                navController,
                registrationViewModel = registrationViewModel
            )
        }
        composable(Screen.LoginScreen.route) {
            SignInScreen(
                navController   = navController,
                onLoginClick    = { email, password ->
                    loginViewModel.login(context, email, password)
                },
                loginViewModel  = loginViewModel
            )
        }
        composable(Screen.HomeBaseScreen.route) {
            user?.let { HomeBaseScreen(navController, it) }
        }

        composable(Screen.HomeModeratorScreen.route) {
            user?.let { HomeGestoreScreen(navController, it) }
        }
        composable(Screen.HomeAdminScreen.route) {
            user?.let { HomeAdminScreen(navController, it, context)}
        }
        composable(Screen.EventView.route) { backStackEntry ->

            val homeEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Screen.HomeBaseScreen.route)
            }
            val homeVM: HomeBaseViewModel = viewModel(homeEntry)

            // 2) Leggo lo stato dal ViewModel
            val event by homeVM.selectedEvent.collectAsState()
            val slots by homeVM.slotService.collectAsState()

            // 3) Quando cambia event.id faccio load
            LaunchedEffect(event?.id) {
                event?.let { homeVM.getSlotService(it.id) }
            }

            // 4) Se ho un event valido, mostro EventView
            event?.let { ev ->
                val category = homeVM.getCategoryById(ev.codCategoria)
                EventView(
                    navController = navController,
                    event         = ev,
                    user          = user!!,
                    category      = category,
                    slotService   = slots
                )
            }
        }



        composable(Screen.ProfileBaseView.route) {
            user?.let { ProfileBaseView(navController, it, context) }
        }
        composable(Screen.ProfileGestoreView.route) {
            user?.let { ProfileGestoreView(navController, it, context) }
        }
        composable(Screen.AllReservationView.route) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Screen.HomeBaseScreen.route)
            }
            val homeVM: HomeBaseViewModel = viewModel(parentEntry)
            AllReservationView(navController, homeVM, user!!)
        }
        composable(
            Screen.ReservationView.route,
            arguments = listOf(navArgument("reservationId") { type = NavType.IntType })

        ) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Screen.HomeBaseScreen.route)
            }
            val homeVM: HomeBaseViewModel = viewModel(parentEntry)
            val reservationId = backStackEntry.arguments!!.getInt("reservationId")
            ReservationView(navController, reservationId, homeVM)
        }
        composable(Screen.CreateEventView.route) {
            CreateEventView(
                navController = navController,
                user = user
            )
        }
    }
}
