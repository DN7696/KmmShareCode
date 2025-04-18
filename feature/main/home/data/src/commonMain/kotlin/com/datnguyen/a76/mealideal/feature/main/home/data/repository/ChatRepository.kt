package com.datnguyen.a76.mealideal.feature.main.home.data.repository

import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.core.data.utils.safeApiCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToType
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.ChatGateway
import io.ktor.client.HttpClient
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.append
import kotlinx.serialization.Serializable

class ChatRepository(private val httpClient: HttpClient) : ChatGateway {

    private val apiKey = "YOUR_API_KEY" // Hard code for now

    override suspend fun sendMessage(message: String): AppResult<String> {
        val chatResponse = safeApiCall<ChatResponse> {
            httpClient.post(urlString = "https://api.openai.com/v1/chat/completions") {
                headers {
                    this.append(HttpHeaders.ContentType, ContentType.Application.Json)
                    this.append(HttpHeaders.Authorization, "Bearer ${AppPublicConfig.AI_KEY}")
                }
                setBody(
                    ChatRequest(
                        model = "gpt-3.5-turbo",
                        messages = listOf(
                            Message(role = "user", content = message)
                        )
                    )
                )
            }
        }

        return chatResponse.mapResultToType {
            it.choices.firstOrNull()?.message?.content
                ?: "Sorry, I couldn't process your request."
        }
    }
}

@Serializable
data class ChatRequest(
    val model: String,
    val messages: List<Message>
)

@Serializable
data class Message(
    val role: String,
    val content: String
)

@Serializable
data class ChatResponse(
    val choices: List<Choice>
)

@Serializable
data class Choice(
    val message: Message
) 