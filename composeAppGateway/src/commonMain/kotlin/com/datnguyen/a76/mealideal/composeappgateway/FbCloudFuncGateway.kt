package com.datnguyen.a76.mealideal.composeappgateway

interface FbCloudFuncGateway {
    suspend fun getOpenAIKey(): String?
}