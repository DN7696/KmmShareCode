package com.datnguyen.a76.mealideal.feature.auth.data.repository

import com.datnguyen.a76.mealideal.core.appfirebase.AnalyticsEvent
import com.datnguyen.a76.mealideal.core.appfirebase.AnalyticsParam
import com.datnguyen.a76.mealideal.core.appfirebase.FbAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.FbAuth
import com.datnguyen.a76.mealideal.core.appfirebase.FbFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.FbMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbRemoteConfig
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
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
//import dev.gitlive.firebase.Firebase
//import dev.gitlive.firebase.firestore.FirebaseFirestoreException
//import dev.gitlive.firebase.messaging.messaging
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AuthRepository(
    private val httpClient: HttpClient,
    private val defaultFactory: SettingsFactory,
    private val encryptedFactory: EncryptedSettingsFactory,
    private val localDatabase: LocalDatabase,
    private val nativeRemoteConfig: FbRemoteConfig,
    private val nativeFcm: FbMessenger,
    private val nativeAuth: FbAuth,
    private val nativeAnalytics: FbAnalytics,
    private val nativeFireStore: FbFireStore
) : AuthGateway {
    private val normalSettings = defaultFactory.create("normal_settings")
    private val secureSettings = encryptedFactory.create("secure_settings")

//    private val messaging = Firebase.messaging

//    suspend fun getToken(): String? {
//        return try {
//            messaging.getToken()
//        } catch (e: Exception) {
//            null
//        }
//    }
//
//    suspend fun subscribeToTopic(topic: String) {
//        messaging.subscribeToTopic(topic)
//    }

//    suspend fun unsubscribeFromTopic(topic: String) {
//        messaging.unsubscribeFromTopic(topic)
//    }

    override suspend fun loginSuspend(): AppResult<String> {
        return safeApiCall {
            httpClient.get(urlString = "https://ktor.io/docs/") {
//            parameter("key", "value")
//            header("key", "value")
//            contentType(ContentType.Application.Json)
//            setBody(body)
//            setRetryPolicy(RetryPolicy())
            }.toString()
        }
    }

    override fun loginFlow(): Flow<AppResult<String>> {
        // Demo encrypt key-value
        secureSettings.putString("mykey", "he nho encrypt")
        normalSettings.putString("mykey", "he nho normal")

        // Demo sqldelight
        localDatabase.clearAndCreateLaunches(
            listOf(
                RocketLaunch(
                    1,
                    "mission db",
                    "detail",
                    true,
                    com.datnguyen.a76.mealideal.core.data.db.Links(null, null)
                )
            )
        )
        val getFromDb = localDatabase.getAllLaunches().firstOrNull()?.missionName ?: "failed db"

        // Demo FireStore
//        val firebaseFirestore = Firebase.firestore
//        val userResponse =
//            firebaseFirestore.collection("User").get()
//        val users = userResponse.documents.map {
//            it.data<User>()
//        }

        // demo RemoteConfig tu native code
//        nativeRemoteConfig.fetchAndActivate(false)
//        nativeRemoteConfig.getLong("currentKeyVersion").toString()

        return flow {
            try {
                nativeRemoteConfig.fetchAndActivate(false)
                nativeRemoteConfig.getLong("currentKeyVersion").toString()

                val _token = nativeFcm.getToken()
                nativeFcm.subscribeToTopic("my_topic_2")
                println("my token = $_token")

                val userResponse =
                    nativeFireStore.getDocuments("User")

                emit(
                    AppResult.Success(
                        data = "hello FireStore ${userResponse}"
                    )
                )
            } catch (ex: Exception) {
                emit(
                    AppResult.Error(
                        ErrorEntity.CommonError(
                            message = ex.message ?: "",
                            errorType = ErrorType.UNKNOWN
                        )
                    )
                )
            }
        }
//        return safeApiCallFlow {
//            httpClient.get(urlString = "https://ktor.io/docs/").toString()
//        }
    }

    override suspend fun signInWithEmail(email: String, password: String): AppResult<User?> {
        val res = nativeAuth.signInWithEmail(email, password)
        if (res) {
            // log to analytics
            nativeAnalytics.logEvent(AnalyticsEvent.LOGIN, mapOf(
                AnalyticsParam.SCREEN_NAME to "Login with email happend"
            ))
            nativeAnalytics.setUserProperty(AnalyticsEvent.LOGIN, "mY user properties")

            // return res
            val user = getCurrentUser()
            return user
        } else {
            return AppResult.Error(ErrorEntity.CommonError(message = "Login error", errorType = ErrorType.AUTH))
        }
    }

    override suspend fun signUpWithEmail(email: String, password: String): AppResult<Boolean> {
        return AppResult.Success(nativeAuth.signUpWithEmail(email, password))
    }

    override suspend fun signOut(): AppResult<Unit> {
        return AppResult.Success(nativeAuth.signOut())
    }

    override fun getCurrentUser(): AppResult<User?> {
        val authUser = nativeAuth.getCurrentUser()
        return AppResult.Success(authUser?.let {
            User(
                uid = authUser.uid,
                photoUrl = authUser.photoUrl,
                displayName = authUser.displayName,
                email = authUser.email,
            )
        })
    }

    override suspend fun sendPasswordReset(email: String): AppResult<Unit> {
        return AppResult.Success(nativeAuth.sendPasswordReset(email))
    }

    override suspend fun signInWithGoogle(googleIdToken: String): AppResult<User?> {
        val authUser = nativeAuth.signInWithGoogle(googleIdToken)
        return AppResult.Success(User(
            uid = authUser.uid,
            photoUrl = authUser.photoUrl,
            displayName = authUser.displayName,
            email = authUser.email,
        ))
    }
}