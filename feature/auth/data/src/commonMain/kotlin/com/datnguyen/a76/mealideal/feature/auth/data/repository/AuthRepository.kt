package com.datnguyen.a76.mealideal.feature.auth.data.repository

import com.datnguyen.a76.mealideal.core.data.db.LocalDatabase
import com.datnguyen.a76.mealideal.core.data.db.RocketLaunch
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.data.utils.safeApiCall
import com.datnguyen.a76.mealideal.core.data.utils.safeApiCallFlow
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.russhwolf.settings.get
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

class AuthRepository(
    private val httpClient: HttpClient,
    private val defaultFactory: SettingsFactory,
    private val encryptedFactory: EncryptedSettingsFactory,
    private val localDatabase: LocalDatabase
) : AuthGateway {
    private val normalSettings = defaultFactory.create("normal_settings")
    private val secureSettings = encryptedFactory.create("secure_settings")

    override suspend fun loginSuspend(): AppResult<String> {
        return safeApiCall {
            httpClient.get(urlString = "https://ktor.io/docs/"){
//            parameter("key", "value")
//            header("key", "value")
//            contentType(ContentType.Application.Json)
//            setBody(body)
//            setRetryPolicy(RetryPolicy())
            }.toString()
        }
    }

    override fun loginFlow(): Flow<AppResult<String>> {
        secureSettings.putString("mykey", "he nho encrypt")
        normalSettings.putString("mykey", "he nho normal")

        localDatabase.clearAndCreateLaunches(listOf(RocketLaunch(1, "mission db", "detail", true, com.datnguyen.a76.mealideal.core.data.db.Links(null, null))))

        localDatabase.getAllLaunches().firstOrNull()?.missionName ?: "failed db"
        return flow {
            emit(AppResult.Success(data = localDatabase.getAllLaunches().firstOrNull()?.missionName ?: "failed db"))
        }
        return safeApiCallFlow {
            httpClient.get(urlString = "https://ktor.io/docs/").toString()
        }
    }
}