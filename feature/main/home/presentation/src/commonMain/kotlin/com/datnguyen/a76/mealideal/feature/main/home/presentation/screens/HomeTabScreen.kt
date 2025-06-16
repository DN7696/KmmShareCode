package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens

import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.datnguyen.a76.mealideal.core.ads.PlatformAdInit
import com.datnguyen.a76.mealideal.core.ads.createInterstitialAdManager
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home.HomeScreen

class HomeTabScreen : IHomeTabScreen {
    @Composable
    override fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInHomeTabFlow: (ScreenRouter) -> Unit,
        goToScreenInSettingTabFlow: (ScreenRouter) -> Unit
    ) {
        HomeScreen()
    }

}

class HomeTabDetailScreen: IHomeTabDetailScreen {
    @Composable
    override fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInHomeTabFlow: (ScreenRouter) -> Unit,
        goToScreenInSettingTabFlow: (ScreenRouter) -> Unit
    ) {
        var messageText by rememberSaveable {
            mutableStateOf("")
        }
        val adManager = remember { createInterstitialAdManager() }
        var isLoading = remember { true }
        var adStatus by remember { mutableStateOf("Initializing...") }

        if (isLoading) {
            CircularProgressIndicator()
        }

        PlatformAdInit(
            adManager = adManager,
            onInitialized = {
                adStatus = "Loading ad..."

                // Auto load ad when initialized
                adManager.loadAd(
                    onLoaded = {
                        adStatus = "Ad loaded, showing..."
                        println("✅ Ad loaded, auto showing...")
                        isLoading = false
                        // Auto show immediately after load
                        adManager.showAd(
                            onShown = {
                                adStatus = "Ad is showing"
                                println("✅ Ad is displaying")
                                isLoading = false
                            },
                            onDismissed = {
                                adStatus = "Ad dismissed, ready to load next"
                                println("✅ Ad dismissed")
                                isLoading = false
                            }
                        )
                    },
                    onFailed = { error ->
                        adStatus = "Failed to load ad: $error"
                        println("❌ Failed to load: $error")
                    }
                )
            }
        )
    }
}