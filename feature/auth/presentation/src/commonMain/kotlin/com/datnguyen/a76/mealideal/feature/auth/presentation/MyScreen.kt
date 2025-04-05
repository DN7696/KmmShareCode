package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.datnguyen.a76.mealideal.core.appdesign.extensions.appColor
import com.datnguyen.a76.mealideal.core.appdesign.extensions.appFont
import com.datnguyen.a76.mealideal.core.appdesign.extensions.appPlurals
import com.datnguyen.a76.mealideal.core.appdesign.extensions.appString
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.compose.painterResource
import dev.icerock.moko.resources.compose.readTextAsState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MyScreen(viewModel: MyViewModel = koinViewModel()) {
    val state by viewModel.loginFlow.collectAsState()
    when {
        state.isLoading -> {
            CircularProgressIndicator()
        }

        state.error != null -> {
            Text(
                text = getErrorMessage(state.error),
                color = MaterialTheme.colors.error
            )
        }

        state.data != null -> {
            val assetContent: String? by SharedRes.assets.some_asset_txt.readTextAsState()
            val assetContent1: String? by SharedRes.assets.innerDir2.innerText_txt.readTextAsState()
            val assetContent2: String? by SharedRes.assets.addtionalDir.innerDir.innerText_txt.readTextAsState()
            val assetContent3: String? by SharedRes.assets.addtionalDir.second_inner_text_file_txt.readTextAsState()

            val fileContent: String? by SharedRes.files.some_file_txt.readTextAsState()

            Column {

                Text(text = "Data: ${state.data}")
                Text(text = appString(SharedRes.strings.new_mes))
                Text(
                    text = appString(SharedRes.strings.hello_user, "dat"),
                    color = appColor(SharedRes.colors.valueColor),
                    fontFamily = appFont(SharedRes.fonts.cormorant_italic)
                )
                Image(painter = painterResource(SharedRes.images.car_black), "")
            }
        }
    }
}

fun getErrorMessage(error: ErrorEntity?): String {
    if (error == null) return ""
    return when (error) {
        is ErrorEntity.NetworkError -> "Network error. Please check your connection."
        is ErrorEntity.ServerError -> "Server error. Please try again later."
        is ErrorEntity.AuthError -> "Authentication error. Please login again."
        is ErrorEntity.NotFoundError -> "Resource not found."
        is ErrorEntity.TimeoutError -> "Connection timed out. Please try again."
        is ErrorEntity.CommonError -> {
            when (error.errorType) {
                ErrorType.NETWORK -> "Network issue. Please check your connection."
                ErrorType.SERVER -> "Server issue. Please try again later."
                ErrorType.AUTH -> "Authentication issue. Please login again."
                ErrorType.TIMEOUT -> "Connection timed out. Please try again."
                ErrorType.UNKNOWN -> error.message ?: "Unknown error occurred."
                ErrorType.IO -> "IO"
                ErrorType.NOTE_APP_NOT_RETRY -> "retry"
            }
        }

        is ErrorEntity.DomainSpecificError -> "sgsdg"
    }
}
