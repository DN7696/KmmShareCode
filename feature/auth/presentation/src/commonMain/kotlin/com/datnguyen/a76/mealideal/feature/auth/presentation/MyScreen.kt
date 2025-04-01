package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.launch

@Composable
fun MyScreen() {
    val scope = rememberCoroutineScope()
    var text by remember { mutableStateOf("Loading") }
//    LaunchedEffect(true) {
//        scope.launch {
//            text = try {
//                MyScreenApi().greeting()
//            } catch (e: Exception) {
//                e.message ?: "error"
//            }
//        }
//    }
    Text(text)
}

class MyScreenApi {
    private val client = HttpClient()

    suspend fun greeting(): String {
        val response = client.get("https://ktor.io/docs/")
        return response.bodyAsText()
    }
}