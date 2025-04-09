package com.datnguyen.a76.mealideal.feature.auth.presentation

import kotlinx.serialization.Serializable

@Serializable
data class Post(
    val id: String,
    val author: String,
    val title: String,
    val description: String,
)