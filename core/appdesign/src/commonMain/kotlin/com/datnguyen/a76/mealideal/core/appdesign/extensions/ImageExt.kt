package com.datnguyen.a76.mealideal.core.appdesign.extensions

import androidx.compose.runtime.Composable
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun appImagePainter(id: ImageResource) = painterResource(id)
