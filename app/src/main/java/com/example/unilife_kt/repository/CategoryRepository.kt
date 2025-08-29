package com.example.unilife_kt.repository

import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.data.entity.Category


class CategoryRepository {

    suspend fun fetchCategory(): List<Category> {
        return ApiManager.api.getCategory()
    }
}

