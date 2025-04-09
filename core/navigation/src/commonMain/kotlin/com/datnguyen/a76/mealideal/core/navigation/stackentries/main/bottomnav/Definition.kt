package com.datnguyen.a76.mealideal.core.navigation.stackentries.main.bottomnav

import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.StringResource

sealed class Routes(var route: String) {
    data object Home : Routes("home")
    data object Setting : Routes("setting")
    data object HomeDetail : Routes("homeDetail")
    data object SettingDetail : Routes("settingDetail")
}

data class NavigationItem(
    val unSelectedIcon: ImageResource,
    val selectedIcon: ImageResource,
    val title: StringResource,
    val route: String
)

val navigationItemsLists = listOf(
    NavigationItem(
        unSelectedIcon = SharedRes.images.car_black,
        selectedIcon = SharedRes.images.car_black,
        title = SharedRes.strings.home_tab_title,
        route = Routes.Home.route,
    ),
    NavigationItem(
        unSelectedIcon = SharedRes.images.car_black,
        selectedIcon = SharedRes.images.car_black,
        title = SharedRes.strings.setting_tab_title,
        route = Routes.Setting.route,
    ),
)