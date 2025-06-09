package com.datnguyen.a76.mealideal.core.navigation

import androidx.navigation.NavController

fun NavController.navigateSingleTopTo(route: ScreenRouter) =
    this.navigate(route) {
        popUpTo(route) { inclusive = false } // Clear everything up to A
        // This one only run if route is ont top -> that's why we need popUpTo it first
        launchSingleTop = true
    }