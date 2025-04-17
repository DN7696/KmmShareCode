package com.datnguyen.a76.mealideal.core.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface CurrentUserGateway {
    fun getCurrentUser(): AppResult<User?>
}