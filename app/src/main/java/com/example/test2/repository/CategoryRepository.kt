package com.example.test2.repository

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import com.example.test2.data.api.ApiManager
import com.example.test2.data.entity.Category
import com.example.test2.repository.JsonParser
import org.json.JSONArray
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

class CategoryRepository : JsonParser {

    private val categories = mutableListOf<Category>()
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
        categories.clear()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val id = obj.getInt("id")
            val name = obj.getString("descrizione")
            val photoBase64 = obj.getString("immagine")

            val photoBytes = Base64.decode(photoBase64)
            val bitmap = BitmapFactory.decodeByteArray(photoBytes, 0, photoBytes.size)

            categories.add(Category(id, name, bitmap))
        }
    }

    fun getCategories(): List<Category> = categories
}
