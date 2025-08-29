package com.example.unilife_kt.data.entity

data class Category(
    val CodCategoria: Int,
    val Descrizione: String,
    val Immagine: String
)

 {
    override fun toString(): String {
        return "Category(id=$CodCategoria, name='$Descrizione', photo=$Immagine)"
    }
}