package com.example.unilife_kt.ui.composeNavigation

sealed class Screen(val route: String) {
    object LoginScreen : Screen("login")
    object RegisterScreen : Screen("register")
    object HomeBaseScreen : Screen("home_base")
    object HomeModeratorScreen : Screen("home_moderator")
    object HomeAdminScreen : Screen("home_admin")
    object EventView : Screen("event_view")
    object ProfileBaseView : Screen("profile_base_view")
    object ProfileGestoreView : Screen("profile_gestore_view")
    object ReservationView : Screen("reservation_view/{reservationId}") {
        fun createRoute(reservationId: Int) = "reservation_view/$reservationId"
    }

    object AllReservationView : Screen("all_reservation_view")
    object CreateEventView : Screen("create_event")
}
