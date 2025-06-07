package com.datnguyen.a76.mealideal.homeWrapper

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.IHomeWrapperScreen
import com.datnguyen.a76.mealideal.core.resources.SharedRes

class HomeWrapperScreen : IHomeWrapperScreen {

    @Composable
    override fun getScreen(
        currentTabIndex: Int,
        onTabIndexChange: (Int) -> Unit,
        homeWrapperNavHost: @Composable () -> Unit
    ) {
        val bottomNavigationItems = listOf(
            BottomNavData(
                tabIndex = 0,
                tabStringId = SharedRes.strings.home_tab_title,
                selectedIcon = SharedRes.images.car_black,
                unSelectedIcon = SharedRes.images.car_black,
            ),
            BottomNavData(
                tabIndex = 0,
                tabStringId = SharedRes.strings.setting_tab_title,
                selectedIcon = SharedRes.images.car_black,
                unSelectedIcon = SharedRes.images.car_black,
            ),
        )

        Scaffold(
            bottomBar = {
                BottomNavigation(
                    modifier = Modifier.Companion.fillMaxWidth(),
                    backgroundColor = Color.Companion.White,
                    contentColor = Color.Companion.Black
                ) {
                    bottomNavigationItems.forEach { bottomItem ->
                        val label = @Composable {
                            Text(appString(id = bottomItem.tabStringId!!))
                        }
                        BottomNavigationItem(
                            icon = {
                                (if (currentTabIndex == bottomItem.tabIndex) bottomItem.selectedIcon else bottomItem.unSelectedIcon)?.let {
                                    Image(painter = appLocalImagePainter(it), "")
                                }
                            },
                            label = if (bottomItem.tabStringId != null) label else null,
                            selected = currentTabIndex == bottomItem.tabIndex,
                            onClick = {
                                onTabIndexChange.invoke(bottomItem.tabIndex)
                            }
                        )
                    }
                }
            }
        ) { paddingValues ->
            Box(Modifier.Companion.padding(paddingValues)) {
                homeWrapperNavHost
            }
        }
    }
}