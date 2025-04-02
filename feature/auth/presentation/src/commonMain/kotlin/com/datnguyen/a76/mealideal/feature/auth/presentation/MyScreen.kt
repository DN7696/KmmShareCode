package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.launch

@Composable
fun MyScreen(loginSuspendUseCase: LoginSuspendUseCase) {
    val scope = rememberCoroutineScope()
    var text by remember { mutableStateOf("Loading") }
    LaunchedEffect(true) {
        scope.launch {
            text = try {
                MyScreenApi(loginSuspendUseCase).greeting()
            } catch (e: Exception) {
                e.message ?: "error"
            }
        }
    }
    Text(text)
}

class MyScreenApi(val loginSuspendUseCase: LoginSuspendUseCase) {


    suspend fun greeting(): String {
        return (loginSuspendUseCase.invoke() as? AppResult.TypeSuccess<String>)?.data ?: "sdfsdg"
    }
}