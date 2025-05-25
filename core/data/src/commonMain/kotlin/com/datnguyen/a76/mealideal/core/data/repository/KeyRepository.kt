package com.datnguyen.a76.mealideal.core.data.repository

import com.datnguyen.a76.mealideal.composeappgateway.FbCloudFuncGateway
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.domain.gateway.KeyGateway
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType

class KeyRepository(
    private val nativeCloudFunc: FbCloudFuncGateway,
    encryptedFactory: EncryptedSettingsFactory,
) : KeyGateway {
    companion object {
        private const val AI_KEY = "AiKeyRepository.AI_KEY"
        private const val WEATHER_KEY = "AiKeyRepository.WEATHER_KEY"
    }

    private val secureSettings = encryptedFactory.create("secure_settings_key")

    override suspend fun getAiKey(): AppResult<String> {
        var key: String? = secureSettings.getString(AI_KEY, "")

//        if (key.isNullOrBlank()) {
//            key = nativeCloudFunc.getOpenAIKey()
//            if (key.isNullOrBlank()) {
//                return AppResult.Error(
//                    ErrorEntity.CommonError(
//                        message = "Key error",
//                        errorType = ErrorType.IO
//                    )
//                )
//            }
//            secureSettings.putString(AI_KEY, key)
//        }
        return AppResult.Success(key ?: "")
    }

    override fun clearCurrentAiKey() {
        secureSettings.remove(AI_KEY)
    }

    override suspend fun getWeatherKey(): AppResult<String> {
        return AppResult.Success(AppPublicConfig.WEATHER_KEY)
    }

    override fun clearCurrentWeatherKey() {
        secureSettings.remove(WEATHER_KEY)
    }
}