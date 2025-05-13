package com.example.test2.data.entity

import android.graphics.Bitmap

class Category(
    val id: Int,
    val name: String,
    val photo: Bitmap?
) {
    override fun toString(): String {
        return "Category(id=$id, name='$name', photo=$photo)"
    }
}