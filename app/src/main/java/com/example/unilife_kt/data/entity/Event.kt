package com.example.unilife_kt.data.entity

data class Event(
    val id: Int,
    val name: String,
    val description: String,
    val codCategoria: Int,
    val photos: List<String>,
    val logo: String,
    val dataInizio: String,
    val dataFine: String,
    val latitudine: Int,
    val longitudine: Int,
    val numVal: Int,
    val totVal: Int,
    val via: String,
    val info: String,
    val utente: String
)

{
    override fun toString(): String {
        return "Event(id=$id, name='$name', description='$description', category=$codCategoria, logo=$photos, photos=$photos, dataInizio='$dataInizio', dataFine='$dataFine', latitudine='$latitudine', longitudine='$longitudine', numVal=$numVal"
    }
}
