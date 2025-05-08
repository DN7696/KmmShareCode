package com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.IAppScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator

interface ICountryScreen: IAppScreen {
    @Composable
    fun getScreen(navController: ICountryNavigator, modifier: Modifier)
}