package com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface SignOutGateway {
    suspend fun signOut(): AppResult<Unit>
}