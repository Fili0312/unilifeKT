package com.example.test2.repository

import org.json.JSONArray

interface JsonParser {
    var URL: String

    fun setUrl(url : String)
    suspend fun getJson() : JSONArray
    fun parseJson(jsonArray: JSONArray)

}