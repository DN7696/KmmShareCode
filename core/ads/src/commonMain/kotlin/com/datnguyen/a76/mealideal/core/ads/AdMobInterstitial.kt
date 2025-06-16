package com.datnguyen.a76.mealideal.core.ads

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.datnguyen.a76.mealideal.config.AppPublicConfig

interface InterstitialAdManager {
    fun initialize(platformContext: Any)
    fun loadAd(
        adUnitId: String = AppPublicConfig.ADS_INTERSTITIAL_TEST,
        onLoaded: () -> Unit,
        onFailed: (String) -> Unit
    )

    fun showAd(onShown: () -> Unit, onDismissed: () -> Unit)
    fun isLoaded(): Boolean
}

expect fun createInterstitialAdManager(): InterstitialAdManager

@Composable
expect fun PlatformAdInit(
    adManager: InterstitialAdManager,
    onInitialized: () -> Unit
)