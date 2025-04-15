package com.datnguyen.a76.mealideal.feature.auth.domain.model

data class User(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val photoUrl: String?
)