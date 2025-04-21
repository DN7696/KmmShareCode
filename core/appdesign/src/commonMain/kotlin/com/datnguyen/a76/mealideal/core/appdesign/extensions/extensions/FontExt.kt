package com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import dev.icerock.moko.resources.FontResource
import dev.icerock.moko.resources.compose.fontFamilyResource

@Composable
fun appFont(id: FontResource): FontFamily {
    return fontFamilyResource(id)
}