package com.example.unilife_kt.ui.screen.base

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.unilife_kt.data.entity.User
import com.example.unilife_kt.ui.components.singleComponents.WaveBackground
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unilife_kt.repository.InternalStorageManager
import com.example.unilife_kt.ui.composeNavigation.Screen
import com.example.unilife_kt.viewmodel.HomeBaseViewModel

@Composable
fun ProfileBaseView(
    navController: NavController,
    user: User,
    context: Context,
) {
    val internalStorageManager = remember { InternalStorageManager() }
    // Obtain ViewModel for logout logic
    val viewModel: HomeBaseViewModel = viewModel()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),

        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            WaveBackground()
        }
        item {
            Button(
                onClick = {
                    // Clear user session or token
                    internalStorageManager.deleteFileFromInternalStorage(context)

                    // 2) navigo al Login **azzerrando** tutte le schermate precedenti
                    navController.navigate(Screen.LoginScreen.route) {
                        // qui prendo l’ID della prima destinazione del grafo e la rimuovo (inclusive = true)
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .padding(horizontal = 16.dp)
            ) {
                Text(text = "Logout")
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

    }
}