package com.example.unilife_kt.data.api

import android.content.Context
import com.example.unilife_kt.repository.InternalStorageManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val context: Context) : Interceptor {
    private val storageManager = InternalStorageManager()

    override fun intercept(chain: Interceptor.Chain): Response {
        val userToken = storageManager.getValueByKey(context, "token")

        val requestBuilder = chain.request().newBuilder()

        if (userToken.isNotEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $userToken")
        }


        requestBuilder.addHeader("Accept", "application/json")

        return chain.proceed(requestBuilder.build())
    }
}

