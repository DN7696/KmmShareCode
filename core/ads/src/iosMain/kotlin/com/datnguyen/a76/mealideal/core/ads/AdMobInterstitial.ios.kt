package com.datnguyen.a76.mealideal.core.ads

import androidx.compose.runtime.Composable

actual fun createInterstitialAdManager(): InterstitialAdManager {
    return IOSInterstitialAdManager()
}

class IOSInterstitialAdManager : InterstitialAdManager {
    override fun initialize(platformContext: Any) {
        println("iOS AdManager initialized")
    }

    override fun loadAd(adUnitId: String, onLoaded: () -> Unit, onFailed: (String) -> Unit) {
        println("iOS loading ad: $adUnitId")
        onLoaded() // Placeholder
    }

    override fun showAd(onShown: () -> Unit, onDismissed: () -> Unit) {
        println("iOS showing ad")
        onShown()
    }

    override fun isLoaded(): Boolean = true
}

@Composable
actual fun PlatformAdInit(
    adManager: InterstitialAdManager,
    onInitialized: () -> Unit
) {

}