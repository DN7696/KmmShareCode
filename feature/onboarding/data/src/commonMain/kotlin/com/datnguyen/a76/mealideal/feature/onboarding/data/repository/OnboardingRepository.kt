package com.datnguyen.a76.mealideal.feature.onboarding.data.repository

import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToType
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData
import kotlinx.serialization.json.Json

class OnboardingRepository(
    defaultFactory: SettingsFactory,
) : OnboardingGateway {

    companion object {
        private const val ONBOARDING_SETTING_KEY = "OnboardingRepository.ONBOARDING_SETTING_KEY"
    }
    private val json = Json { ignoreUnknownKeys = true }
    private val appSettings = defaultFactory.create("app_settings")

    override fun getOnboardingState(): AppResult<OnboardingData> {
        return try {
            val jsonString = appSettings.getStringOrNull(ONBOARDING_SETTING_KEY)
            AppResult.Success(jsonString?.let {
                json.decodeFromString<OnboardingData>(it)
            } ?: OnboardingData())
        } catch (e: Exception) {
            AppResult.Success(OnboardingData())
        }
    }

    override suspend fun updateOnboardingState(state: OnboardingData): AppResult<Unit> {
        return try {
            val jsonString = json.encodeToString(state)
            appSettings.putString(ONBOARDING_SETTING_KEY, jsonString)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            println("adrdrhsdh 5555555 = ${e.message}")
            AppResult.Error(ErrorEntity.CommonError(message = "Failed to save onboarding state: ${e.message}"))
        }
    }

    override fun isPassedOnboarding(): AppResult<Boolean> {
        return getOnboardingState().mapResultToType {
            it.isCompleted
        }
    }
}