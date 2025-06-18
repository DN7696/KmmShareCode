package com.datnguyen.a76.mealideal.homeWrapper

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appColor
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.Colors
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
            Spacer(modifier = Modifier.height(1.dp).fillMaxWidth().background(AppTheme.Colors.surface))
            BottomNavigation(
                elevation = 30.dp,
                modifier = Modifier.Companion.fillMaxWidth(),
                backgroundColor = AppTheme.Colors.background,
                contentColor = AppTheme.Colors.onBackground,
            ) {
                bottomNavigationItems.forEach { bottomItem ->
                    val isTabSelected = {
                        currentTabIndex == bottomItem.tabIndex
                    }
                    val label = @Composable {
                        Text(
                            appString(id = bottomItem.tabStringId!!),
                            color = appColor(
                                if (isTabSelected()) SharedRes.colors.selected else SharedRes.colors.unselected
                            )
                        )
                    }
                    BottomNavigationItem(
                        icon = {
                            (if (isTabSelected()) bottomItem.selectedIcon else bottomItem.unSelectedIcon)?.let {
                                Image(
                                    painter = appLocalImagePainter(it),
                                    "",
                                    colorFilter = ColorFilter.tint(
                                        appColor(
                                            if (isTabSelected()) SharedRes.colors.selected else SharedRes.colors.unselected
                                        )
                                    )
                                )
                            }
                        },
                        label = if (bottomItem.tabStringId != null) label else null,
                        selected = isTabSelected(),
                        selectedContentColor = appColor(
                            SharedRes.colors.selected
                        ),
                        unselectedContentColor = appColor(
                            SharedRes.colors.unselected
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