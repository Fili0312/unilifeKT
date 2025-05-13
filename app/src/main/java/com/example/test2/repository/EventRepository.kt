package com.example.test2.repository

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.core.graphics.createBitmap
import com.example.test2.data.api.ApiManager
import com.example.test2.data.entity.Event
import org.json.JSONArray
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

class EventRepository : JsonParser {

    private val events = mutableListOf<Event>()
    override var URL: String = ""

    override fun setUrl(url: String) {
        URL = url
    }

    override suspend fun getJson(): JSONArray {
        val arr = ApiManager().get(URL)
        return Result.success(arr).getOrThrow()
    }

    @OptIn(ExperimentalEncodingApi::class)
    override fun parseJson(jsonArray: JSONArray) {
        events.clear()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)

            val id = obj.getInt("id")
            val name = obj.getString("nome")
            val description = obj.getString("descrizione")
            val categoryName = obj.getString("categoria")
            val dataInizio = obj.getString("dataInizio")
            val dataFine = obj.getString("dataFine")
            val latitudine = obj.getString("latitudine")
            val longitudine = obj.getString("longitudine")
            val numVal = obj.getInt("numVal")
            val totVal = obj.getInt("totVal")
            val via = obj.getString("via")
            val info = obj.getString("info")
            val utente = obj.getString("utente")
            val photos = obj.getJSONArray("immagine")

            var logo: Bitmap = createBitmap(1, 1)
            val images = mutableListOf<Bitmap>()

            for (j in 0 until photos.length()) {
                val photoObj = photos.getJSONObject(j)
                val base64 = photoObj.getString("img")
                val isLogo = photoObj.getString("isLogo") == "1"

                val photoBytes = Base64.decode(base64)
                val bitmap = BitmapFactory.decodeByteArray(photoBytes, 0, photoBytes.size)

                if (isLogo) logo = bitmap else images.add(bitmap)
            }

            val event = Event(
                id, name, description, categoryName, images, logo,
                dataInizio, dataFine, latitudine, longitudine,
                numVal, totVal, via, info, utente
            )

            events.add(event)
        }
    }

    fun getEvents(): List<Event> = events
}
