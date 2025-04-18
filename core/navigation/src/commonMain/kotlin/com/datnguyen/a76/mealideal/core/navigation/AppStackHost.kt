package com.datnguyen.a76.mealideal.core.navigation

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IAuthStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.DefaultAuthStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.DefaultHomeTabStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.DefaultOnboardingStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.DefaultSettingTabStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.DefaultRootStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IHomeTabStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IOnBoardingStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IRootStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackhost.ISettingTabStackHost

interface AppStackHost {
    val rootStackHost: IRootStackHost
    val authStackHost: IAuthStackHost
    val onBoardingStackHost: IOnBoardingStackHost
    val homeTabStackHost: IHomeTabStackHost
    val settingTabStackHost: ISettingTabStackHost
}

class DefaultAppStackHost(
    componentContext: ComponentContext
) : AppStackHost {
    override val rootStackHost: IRootStackHost = DefaultRootStackHost(componentContext)
    override val authStackHost: IAuthStackHost = DefaultAuthStackHost(componentContext)
    override val onBoardingStackHost: IOnBoardingStackHost = DefaultOnboardingStackHost(componentContext)
    override val homeTabStackHost: IHomeTabStackHost = DefaultHomeTabStackHost(componentContext)
    override val settingTabStackHost: ISettingTabStackHost = DefaultSettingTabStackHost(componentContext)
}