package com.datnguyen.a76.mealideal.core.ads

import android.app.Activity
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

actual fun createInterstitialAdManager(): InterstitialAdManager {
    return AndroidInterstitialAdManager()
}

class AndroidInterstitialAdManager : InterstitialAdManager {
    private var interstitialAd: InterstitialAd? = null
    private var context: Context? = null
    private var activity: Activity? = null

    override fun initialize(platformContext: Any) {
        if (platformContext is Context) {
            this.context = platformContext
            this.activity = platformContext as? Activity
        }
    }

    override fun loadAd(
        adUnitId: String,
        onLoaded: () -> Unit,
        onFailed: (String) -> Unit
    ) {
        context?.let { ctx ->
            InterstitialAd.load(
                ctx,
                adUnitId,
                AdRequest.Builder().build(),
                object : InterstitialAdLoadCallback() {
                    override fun onAdLoaded(ad: InterstitialAd) {
                        interstitialAd = ad
                        onLoaded()
                        println("✅ Ad loaded")
                    }

                    override fun onAdFailedToLoad(error: LoadAdError) {
                        interstitialAd = null
                        onFailed(error.message)
                        println("❌ Load failed: ${error.message}")
                    }
                }
            )
        } ?: onFailed("Context not initialized")
    }

    override fun showAd(onShown: () -> Unit, onDismissed: () -> Unit) {
        val ad = interstitialAd
        val act = activity

        if (ad != null && act != null) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    interstitialAd = null
                    onDismissed()
                    println("✅ Ad dismissed")
                }

                override fun onAdShowedFullScreenContent() {
                    onShown()
                    println("✅ Ad shown")
                }

                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    interstitialAd = null
                    println("❌ Show failed: ${error.message}")
                }
            }

            ad.show(act)
            println("🚀 Showing ad...")
        } else {
            println("❌ Cannot show ad: ad=${ad != null}, activity=${act != null}")
        }
    }

    override fun isLoaded(): Boolean = interstitialAd != null
}

@Composable
actual fun PlatformAdInit(
    adManager: InterstitialAdManager,
    onInitialized: () -> Unit
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        adManager.initialize(context)
        onInitialized()
    }
}