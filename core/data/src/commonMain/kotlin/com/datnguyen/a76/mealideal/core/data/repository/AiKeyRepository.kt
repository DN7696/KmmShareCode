package com.datnguyen.a76.mealideal.core.data.repository

import com.datnguyen.a76.mealideal.core.appfirebase.FbCloudFunc
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.domain.gateway.AiKeyGateway
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType

class AiKeyRepository(
    private val nativeCloudFunc: FbCloudFunc,
    encryptedFactory: EncryptedSettingsFactory,
) : AiKeyGateway {
    companion object {
        private const val AI_KEY = "AiKeyRepository.AI_KEY"
    }

    private val secureSettings = encryptedFactory.create("secure_settings_key")

    override suspend fun getKey(): AppResult<String> {
        var key: String? = secureSettings.getString(AI_KEY, "")

        if (key.isNullOrBlank()) {
            key = nativeCloudFunc.getOpenAIKey()
            if (key.isNullOrBlank()) {
                return AppResult.Error(
                    ErrorEntity.CommonError(
                        message = "Key error",
                        errorType = ErrorType.IO
                    )
                )
            }
            secureSettings.putString(AI_KEY, key)
        }
        return AppResult.Success(key)
    }

    override fun clearCurrentKey() {
        secureSettings.remove(AI_KEY)
    }
}