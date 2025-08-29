package com.example.unilife_kt.data.api
import com.example.unilife_kt.data.entity.Category
import com.example.unilife_kt.data.entity.Event
import com.example.unilife_kt.data.entity.Reservation
import com.example.unilife_kt.data.entity.requests.LoginRequest
import com.example.unilife_kt.data.entity.SlotService
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.data.entity.requests.EventRequest
import com.example.unilife_kt.data.entity.requests.GenericResponse
import com.example.unilife_kt.data.entity.requests.RegisterRequest
import com.example.unilife_kt.data.entity.requests.RegistrationResponse
import com.example.unilife_kt.data.entity.requests.ReservationRequest
import com.example.unilife_kt.data.entity.requests.ReservationResponse
import com.example.unilife_kt.data.entity.requests.SlotServicesRequest
import com.example.unilife_kt.data.entity.requests.UserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.Path


interface ApiService {
    @GET("categorie")
    suspend fun getCategory(): List<Category>

    @GET("eventi")
    suspend fun getEvents(): List<Event>

    @GET("utenti")
    suspend fun getUsers(): List<UserResponse>

    @GET("events_by_user/{userId}")
    suspend fun getEventsByUser(
        @Path("userId") userId: Int
    ): List<Event>

    @GET("prenotazioni/{userId}")
    suspend fun getPrenotazioniByUser(
        @Path("userId") userId: Int
    ): List<Reservation>

    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<User>

    @POST("register")
    suspend fun register(@Body request: RegisterRequest): Response<RegistrationResponse>

    @POST("delete_user/{userId}")
    suspend fun deleteUser(
        @Path("userId") userId: Int
    ): GenericResponse

    @POST("delete_event/{eventId}")
    suspend fun deleteEvent(
        @Path("eventId") eventId: Int
    ): GenericResponse

    @POST("get_slot_service")
    suspend fun get_slot_service(@Body request: SlotServicesRequest): List<SlotService>

    @POST("submit_reservation")
    suspend fun submit_reservation(@Body request: ReservationRequest): ReservationResponse

    @POST("crea_evento")
    suspend fun createEvent(@Body body: EventRequest): GenericResponse

}
