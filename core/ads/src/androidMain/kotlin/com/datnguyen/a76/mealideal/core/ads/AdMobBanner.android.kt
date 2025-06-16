package com.datnguyen.a76.mealideal.core.ads

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

@Composable
@androidx.annotation.RequiresPermission(android.Manifest.permission.INTERNET)
actual fun AdMobBanner(modifier: Modifier) {
    AndroidView(
        modifier = modifier.fillMaxWidth().padding(vertical = 8.dp),
        factory = { context ->
            AdView(context).apply {
                setAdSize(AdSize.BANNER)
                adUnitId = AppPublicConfig.ADS_BANNER_TEST // Replace with your ad unit ID
                val request = AdRequest.Builder()
//                request.setAdString("My ads title")
//                request.setContentUrl("https://developers.google.com/admob/android/quick-start")
                loadAd(request.build())
            }
        },
        update = { adView ->
            adView.loadAd(AdRequest.Builder().build())
        }
    )
}