package com.datnguyen.a76.mealideal.core.presentation.screenbase

sealed class DetailScreenMode {
    data object View : DetailScreenMode()
    data object Edit : DetailScreenMode()
    data object Create : DetailScreenMode()
}

