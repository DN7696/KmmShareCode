package com.datnguyen.a76.mealideal.core.navigation.stackentries.main.bottomnav

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun BottomNavigationBar(
    items: List<NavigationItem>,
    currentRoute: String?,
    onItemClick: (NavigationItem) -> Unit
) {
    BottomNavigation(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = AppTheme.Colors.surface,
        contentColor = AppTheme.Colors.onSurface
    ) {
        items.forEach { navigationItem ->
            BottomNavigationItem(
                selected = currentRoute == navigationItem.route,
                onClick = { onItemClick(navigationItem) },
                selectedContentColor = AppTheme.Colors.primary,
                unselectedContentColor = AppTheme.Colors.onSurface.copy(alpha = 0.6f),
                icon = {
                    val iconResource = if (navigationItem.route == currentRoute) {
                        navigationItem.selectedIcon
                    } else {
                        navigationItem.unSelectedIcon
                    }
                    Icon(
                        painter = painterResource(iconResource),
                        contentDescription = appString(navigationItem.title),
                        // modifier = Modifier.size(24.dp)
                    )
                },
//                label = {
//                    Text(
//                        text = appString(navigationItem.title),
//                        style = if (navigationItem.route == currentRoute) AppTheme.Typography.body1
//                        else AppTheme.Typography.caption,
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis
//                    )
//                },
            )
        }
    }
}