package com.datnguyen.a76.mealideal.core.ads

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import com.google.android.gms.ads.MobileAds

@RequiresPermission(Manifest.permission.INTERNET)
fun initAndroidAds(context: Context) {
    MobileAds.initialize(context)
}