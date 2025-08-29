package com.example.unilife_kt


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.unilife_kt.data.api.ApiManager
import com.example.unilife_kt.ui.composeNavigation.Navigation
import com.example.unilife_kt.ui.theme.Test2Theme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

    ApiManager.init(applicationContext)
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
        Test2Theme {
            Navigation()
        }
    }



    }




}

