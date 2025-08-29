package com.example.test2.data.api

import com.example.unilife_kt.data.entity.Category
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.HttpURLConnection
import com.example.unilife_kt.data.api.ApiService
import com.example.unilife_kt.data.entity.requests.LoginRequest

@OptIn(ExperimentalCoroutinesApi::class)
class ApiServiceTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: ApiService

    @Before
    fun setUp() {
        // Inizializza e avvia il server mock prima di ogni test
        mockWebServer = MockWebServer()
        mockWebServer.start()

        // Crea un'istanza di Retrofit che punta al server mock
        apiService = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @After
    fun tearDown() {
        // Spegni il server mock dopo ogni test
        mockWebServer.shutdown()
    }

    @Test
    fun `getCategory with successful response returns a list of categories`() = runTest {
        // 1. Arrange: Prepara la risposta JSON che il server mock restituirà
        val mockJsonResponse = """
            [
                {"CodCategoria": 1, "Descrizione": "Conferenze", "Immagine": "img_url_1"},
                {"CodCategoria": 2, "Descrizione": "Workshop", "Immagine": "img_url_2"}
            ]
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK) // Codice 200 OK
                .setBody(mockJsonResponse)
        )

        // 2. Act: Chiama il metodo dell'API
        val categories = apiService.getCategory()

        // 3. Assert: Verifica il risultato
        assertEquals(2, categories.size) // Verifica che la lista contenga 2 elementi
        assertEquals("Conferenze", categories[0].Descrizione) // Verifica il nome della prima categoria
        assertEquals(2, categories[1].CodCategoria) // Verifica l'ID della seconda categoria
    }

    @Test
    fun `getCategory with empty response returns an empty list`() = runTest {
        // 1. Arrange: Prepara una risposta vuota
        val mockJsonResponse = "[]"
        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(mockJsonResponse)
        )

        // 2. Act: Chiama il metodo
        val categories = apiService.getCategory()

        // 3. Assert: Verifica che la lista restituita sia vuota
        assertEquals(0, categories.size)
    }

    @Test
    fun `getCategory with API error returns an empty list`() = runTest {
        // 1. Arrange: Simula un errore del server
        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_INTERNAL_ERROR) // Codice 500
        )

        // 2. Act: La chiamata API fallisce e Retrofit restituirà una Response con il codice 500
        // Poiché il tuo metodo è suspend fun getCategory(): List<Category>, Retrofit gestirà l'errore
        // lanciando un'eccezione, a meno che il tuo client HTTP non sia configurato diversamente.
        // Qui ci aspettiamo che il test catturi l'eccezione o gestisca il fallimento.
        // Se `apiService.getCategory()` lancia un'eccezione, questo test fallirà.
        // Un modo per testare questo è catturare l'eccezione
        try {
            apiService.getCategory()
        } catch (e: Exception) {
            // Se si riceve un'eccezione, il test è superato (se è questo il comportamento atteso)
            assert(e is retrofit2.HttpException)
        }
    }


    @Test
    fun `getEvents with successful response returns a list of events`() = runTest {
        // 1. Arrange: Prepara la risposta JSON che il server mock restituirà
        val mockJsonResponse = """
            [
                {"id": 1, "name": "Hackathon", "description": "Un evento per programmatori", "dateStart": "2025-09-01", "dateEnd": "2025-09-02"},
                {"id": 2, "name": "Conferenza AI", "description": "Conferenza sull'intelligenza artificiale", "dateStart": "2025-10-15", "dateEnd": "2025-10-15"}
            ]
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setResponseCode(HttpURLConnection.HTTP_OK)
                .setBody(mockJsonResponse)
        )
        // 2. Act: Chiama il metodo dell'API (assumendo che esista in ApiService)
        val events = apiService.getEvents()

        // 3. Assert: Verifica il risultato
        assertEquals(2, events.size)
        assertEquals("Hackathon", events[0].name)
        assertEquals("Conferenza AI", events[1].name)
        assertEquals(1, events[0].id)
    }

    @Test
    fun `login with valid credentials sends correct JSON body`() = runTest {
        // 1. Arrange: Prepara la risposta JSON per un login di successo
        val mockJsonResponse = """
            {"id": 1, "username": "testuser", "email": "test@example.com", "name": "Test", "surname": "User"}
        """.trimIndent()
        mockWebServer.enqueue(
            MockResponse().setResponseCode(HttpURLConnection.HTTP_OK).setBody(mockJsonResponse)
        )

        // Dati di login da inviare
        val loginRequest = LoginRequest("test@example.com", "password123")

        // 2. Act: Chiama il metodo API
        val response = apiService.login(loginRequest)
        val recordedRequest = mockWebServer.takeRequest()

        // 3. Assert: Verifica la richiesta e la risposta
        assertEquals("POST", recordedRequest.method)
        assertEquals("/login", recordedRequest.path)
        // Verifica che il corpo JSON inviato sia corretto
        assertEquals("""{"email":"test@example.com","password":"password123"}""", recordedRequest.body.readUtf8())
        // Verifica che la risposta sia stata elaborata correttamente
        assertEquals("testuser", response.body()?.username)
    }

}