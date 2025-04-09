package com.datnguyen.a76.mealideal.feature.auth.presentation

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory

class LoginNavigator(
    componentContext: ComponentContext,
    private val onFinished: () -> Unit,
    private val goToRegister: () -> Unit,
) : ILoginNavigator, ComponentContext by componentContext {
    override fun onBackPressed() = onFinished()

    override fun onGoToRegister() = goToRegister()
}

class RegisterNavigator(
    componentContext: ComponentContext,
    private val onFinished: () -> Unit,
    private val goToLogin: () -> Unit
) : IRegisterNavigator, ComponentContext by componentContext {
    override fun onBackPressed() = onFinished()

    override fun onGoToLogin() = goToLogin()
}

class HomeTabNavigator(componentContext: ComponentContext) : IHomeTabNavigator,
    ComponentContext by componentContext {}

class SettingTabNavigator(componentContext: ComponentContext) : ISettingTabNavigator,
    ComponentContext by componentContext {}

class LoginNavigatorFactory : ILoginNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
        onGoToRegister: () -> Unit
    ): ILoginNavigator {
        return LoginNavigator(componentContext, onFinished, onGoToRegister)
    }
}
class RegisterNavigatorFactory : IRegisterNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
        onGoToLogin: () -> Unit
    ): IRegisterNavigator {
        return RegisterNavigator(componentContext, onFinished, onGoToLogin)
    }
}
class HomeTabNavigatorFactory : IHomeTabNavigatorFactory {
    override fun getScreenNavigator(componentContext: ComponentContext): IHomeTabNavigator {
        return HomeTabNavigator(componentContext)
    }
}
class SettingTabNavigatorFactory : ISettingTabNavigatorFactory {
    override fun getScreenNavigator(componentContext: ComponentContext): ISettingTabNavigator {
        return SettingTabNavigator(componentContext)
    }
}

class DefaultDetailNavigator(
    componentContext: ComponentContext,
    private val inputPostParam: Any,
    private val onFinished: () -> Unit,
) : IDetailNavigator, ComponentContext by componentContext {
    override fun getPostInitParam(): Any {
        return inputPostParam
    }

    override fun onBackPressed() = onFinished()
}

class DetailNavigatorFactory : IDetailNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        post: Any,
        onFinished: () -> Unit
    ): IDetailNavigator {
        return DefaultDetailNavigator(componentContext, post, onFinished)
    }
}

class DefaultListNavigator(
    componentContext: ComponentContext,
    private val postClicked: (Any) -> Unit,
    private val createNewPostClicked: () -> Unit,
) : IListNavigator, ComponentContext by componentContext {

    override fun fabClicked() = createNewPostClicked()

    override fun onPostClicked(post: Any) = postClicked(post)
}

class ListNavigatorFactory : IListNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        postClicked: (Any) -> Unit,
        createNewPostClicked: () -> Unit
    ): IListNavigator {
        return DefaultListNavigator(componentContext, postClicked, createNewPostClicked)
    }
}

class CreateNavigatorFactory : ICreateNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit
    ): ICreateNavigator {
        return DefaultCreateNavigator(componentContext, onFinished)
    }
}

class DefaultCreateNavigator(
    componentContext: ComponentContext,
    private val onFinished: () -> Unit,
) : ICreateNavigator, ComponentContext by componentContext {
    override fun onBackPressed() = onFinished()
}