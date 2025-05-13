package com.example.test2.data.api

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONException
import java.io.BufferedWriter
import java.io.IOException
import java.io.OutputStreamWriter
import java.lang.Exception
import java.net.HttpURLConnection
import java.net.URL

class ApiManager {
    companion object {
        private const val BASE_URL = "https://www.e-ntry.it/UNI/Api/"
    }

    suspend fun get(path: String): JSONArray = withContext(Dispatchers.IO) {
        var connection: HttpURLConnection? = null
        try {
            val url = URL(BASE_URL + path)
            connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"

            // Check the response code
            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // Read the input stream
                val inputStream = connection.inputStream
                val response = inputStream.bufferedReader().use { it.readText() }
                // Parsing JSON
                val result = JSONArray(response)
                Log.d("API_RESPONSE", "${result.length()} - $result")
                result
            } else {
                Log.e("API_ERROR", "Request failed with response code: $responseCode")
                JSONArray()
            }
        } catch (e: JSONException) {
            Log.e("API_ERROR", "Errore durante il parsing JSON", e)
            JSONArray() // Return an empty JSONArray in case of parsing error
        } catch (e: IOException) {
            Log.e("API_ERROR", "Errore durante la chiamata API", e)
            JSONArray() // Return an empty JSONArray in case of network error
        } catch (e: java.lang.Exception) {
            Log.e("API_ERROR", "Errore", e)
            JSONArray() // Return an empty JSONArray in case of other error
        } finally {
            connection?.disconnect()
        }
    }


    suspend fun post(path: String, postData: String = ""): JSONArray = withContext(Dispatchers.IO) {
        var connection: HttpURLConnection? = null
        try {
            val url = URL(BASE_URL + path)
            connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "POST"


            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");

            val writer = BufferedWriter(OutputStreamWriter(connection.outputStream))
            writer.write(postData)
            writer.flush()
            writer.close()

            // Check the response code
            val responseCode = connection.responseCode
            //prova

            //fine prova
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // Read the input stream
                val inputStream = connection.inputStream
                val response = inputStream.bufferedReader().use { it.readText() }
                // Parsing JSON
                val result = JSONArray(response)
                Log.d("API_RESPONSE", "${result.length()} - $result")
                result
            } else {
                Log.e("API_ERROR", "Request failed with response code: $responseCode")
                JSONArray()
            }
        } catch (e: JSONException) {
            Log.e("API_ERROR", "Errore durante il parsing JSON", e)
            JSONArray() // Return an empty JSONArray in case of parsing error
        } catch (e: IOException) {
            Log.e("API_ERROR", "Errore durante la chiamata API", e)
            JSONArray() // Return an empty JSONArray in case of network error
        } catch (e: Exception) {
            Log.e("API_ERROR", "Errore", e)
            JSONArray() // Return an empty JSONArray in case of other error
        } finally {
            connection?.disconnect()
        }
    }

}