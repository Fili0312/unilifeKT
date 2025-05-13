package com.example.test2.data.entity

import android.graphics.Bitmap

data class Event(
    val id: Int,
    val name: String,
    val description: String,
    val categoryName: String,
    val photos: MutableList<Bitmap>,
    val logo: Bitmap,
    val dataInizio: String,
    val dataFine: String,
    val latitudine: String,
    val longitudine: String,
    val numVal: Int,
    val totVal: Int,
    val via: String,
    val info: String,
    val utente: String
    // ... altre proprietà dell'evento
){
    override fun toString(): String {
        return "Event(id=$id, name='$name', description='$description', category=$categoryName, logo=$logo, photos=$photos, dataInizio='$dataInizio', dataFine='$dataFine', latitudine='$latitudine', longitudine='$longitudine', numVal=$numVal"
    }
}
