package com.datnguyen.a76.mealideal.homeWrapper

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Colors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appColor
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
                tabIndex = 1,
                tabStringId = SharedRes.strings.setting_tab_title,
                selectedIcon = SharedRes.images.car_black,
                unSelectedIcon = SharedRes.images.car_black,
            ),
        )

        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1.0f)) {
                homeWrapperNavHost()
            }
            Spacer(modifier = Modifier.height(8.dp))
            BottomNavigation(
                elevation = 0.dp,
                modifier = Modifier.Companion.fillMaxWidth(),
                backgroundColor = Color.Companion.White,
                contentColor = Color.Companion.Black,
            ) {
                bottomNavigationItems.forEach { bottomItem ->
                    val isTabSelected = {
                        currentTabIndex == bottomItem.tabIndex
                    }
                    val label = @Composable {
                        Text(
                            appString(id = bottomItem.tabStringId!!),
                            color = if (isTabSelected()) appColor(
                                SharedRes.colors.primary
                            ) else Color.Black
                        )
                    }
                    BottomNavigationItem(
                        icon = {
                            (if (isTabSelected()) bottomItem.selectedIcon else bottomItem.unSelectedIcon)?.let {
                                Image(painter = appLocalImagePainter(it), "")
                            }
                        },
                        label = if (bottomItem.tabStringId != null) label else null,
                        selected = isTabSelected(),
                        selectedContentColor = appColor(
                            SharedRes.colors.primary
                        ),
                        onClick = {
                            onTabIndexChange.invoke(bottomItem.tabIndex)
                        }
                    )
                }
            }
        }
    }
}