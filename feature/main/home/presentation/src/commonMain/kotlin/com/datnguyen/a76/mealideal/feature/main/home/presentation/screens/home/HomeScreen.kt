package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.Colors
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.meal.presentation.screen.MealRecommendScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    when (state) {
        is BaseScreenState.Loading -> {
            LoadingScreen()
        }

        is BaseScreenState.Success -> {
            val data = (state as BaseScreenState.Success<HomeScreenSuccessDataState>).data

            Box(modifier = Modifier.fillMaxSize()) {

                Image(
                    painter = appLocalImagePainter(SharedRes.images.car_black),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alpha = 0.1f
                )

                data.meal?.let { MealRecommendScreen(it) }
            }
        }

        is BaseScreenState.Error -> {
            ErrorScreen(
                errorStringResId = (state as BaseScreenState.Error).messageErrorResId,
                onRetry = { viewModel.loadInitialState() }
            )
        }
    }
}

