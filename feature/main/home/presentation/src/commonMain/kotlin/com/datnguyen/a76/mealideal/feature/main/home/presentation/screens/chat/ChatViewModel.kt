package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.feature.main.home.domain.model.ChatMessage
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.IChatUseCase
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.IGetMealRecommendationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class ChatViewModel(
    private val chatUseCase: IChatUseCase,
    private val getMealRecommendationUseCase: IGetMealRecommendationUseCase
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        getMealRecommendation()
    }

    private fun getMealRecommendation() {
        viewModelScope.launch {
            val result = getMealRecommendationUseCase()
            result.handleResult(onSuccess = {
                println("11111111111 - ${it}")
            })
        }
    }

    fun sendMessage(message: String) {
        val userMessage = ChatMessage(
            id = Random.nextLong().toString(),
            content = message,
            isUser = true
        )

        _messages.value += userMessage
        _isLoading.value = true
        
        viewModelScope.launch {
            val result = chatUseCase(message)
            result.handleResult(
                onSuccess = { data ->
                    val botMessage = ChatMessage(
                        id = Random.nextLong().toString(),
                        content = data,
                        isUser = false
                    )
                    _messages.value += botMessage
                    _isLoading.value = false
                },
                onError = { error ->
                    val errorMessage = ChatMessage(
                        id = Random.nextLong().toString(),
                        content = "Error: sg",
                        isUser = false
                    )
                    _messages.value += errorMessage
                    _isLoading.value = false
                },
                onLoading = {
                    _isLoading.value = true
                }
            )
        }
    }
} 