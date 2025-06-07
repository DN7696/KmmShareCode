package com.datnguyen.a76.mealideal.homeWrapper

import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.StringResource

data class BottomNavData(
    val tabIndex: Int,
    val tabStringId: StringResource? = null,
    val selectedIcon: ImageResource? = null,
    val unSelectedIcon: ImageResource? = null,
)