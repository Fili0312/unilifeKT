package com.example.unilife_kt.repository

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class InternalStorageManager {
    private val authFileName = "auth.txt"

    fun saveFileToInternalStorage(context: Context, content: String) {
        try {
            val file = File(context.filesDir, authFileName) // Get app's internal files directory
            if (!file.exists()) {
                file.createNewFile()
            }
            val outputStream = FileOutputStream(file)
            outputStream.write(content.toByteArray())
            outputStream.close()
        } catch (e: IOException) {
            e.printStackTrace()
            // Handle the exception (e.g., show an error message)
        }
    }

    fun deleteFileFromInternalStorage(context: Context) {
        try {
            val file = File(context.filesDir, authFileName)
            if (file.exists()) {
                file.delete()
            }
        }catch (e : IOException){
            e.printStackTrace()
        }
    }

    fun isAuthenticated(context: Context): Boolean {
        val file = File(context.filesDir, authFileName)
        return file.exists()
    }

    fun readFileFromInternalStorage(context: Context): String {
        try {
            val file = File(context.filesDir, authFileName)
            if (file.exists()) {
                val inputStream = file.inputStream()
                val content = inputStream.bufferedReader().use { it.readText() }
                inputStream.close()
                return content
            }
            else
                return ""
        }catch (e : IOException){
            e.printStackTrace()
            return ""
        }

    }

    fun getValueByKey(context: Context, key: String): String {
        val fileContent = readFileFromInternalStorage(context)
        val lines = fileContent.split("-")
        for (line in lines) {
            val parts = line.split(":")
            if (parts.size == 2 && parts[0].trim() == key) {
                return parts[1].trim()
            }
        }
        return ""
    }

    fun saveValueByKey(context: Context, key: String, value: String) {
        // Leggi tutto il file (può essere stringa vuota se non esiste)
        val fileContent = readFileFromInternalStorage(context)
        // Dividi in coppie "chiave:valore"
        val pairs = if (fileContent.isNotEmpty()) {
            fileContent.split("-").toMutableList()
        } else {
            mutableListOf()
        }

        // Cerca se la chiave esiste già
        var found = false
        for (i in pairs.indices) {
            val parts = pairs[i].split(":")
            if (parts.size == 2 && parts[0].trim() == key) {
                // Sostituisci con il nuovo valore
                pairs[i] = "$key:$value"
                found = true
                break
            }
        }
        // Se non ho trovato la chiave, la aggiungo in coda
        if (!found) {
            pairs.add("$key:$value")
        }

        // Ricompongo il contenuto e riscrivo il file
        val newContent = pairs.joinToString(separator = "-")
        saveFileToInternalStorage(context, newContent)
    }




}
