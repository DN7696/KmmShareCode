package com.datnguyen.a76.mealideal.feature.onboarding.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import org.koin.compose.viewmodel.koinViewModel

class OnboardingScreen : IOnboardingScreen {

    @Composable
    override fun getScreen(navController: IOnboardingNavigator, modifier: Modifier) {
        val viewModel: OnboardingViewModel = koinViewModel()
//        val metrics by viewModel.availableMetrics.collectAsState()
//        val selectedMetrics by viewModel.selectedMetrics.collectAsState()

        Column {
            Text("Select metrics you want to use")
            LazyColumn {
//                items(metrics) { metric ->
//                    MetricSelectionItem(
//                        metric = metric,
//                        isSelected = selectedMetrics.contains(metric),
//                        onToggle = { viewModel.toggleMetric(metric) }
//                    )
//                }
            }
            Button(
                onClick = {
                    viewModel.completeOnboarding()
//                    onComplete()
                }
            ) {
                Text("Continue")
            }
        }
    }
}