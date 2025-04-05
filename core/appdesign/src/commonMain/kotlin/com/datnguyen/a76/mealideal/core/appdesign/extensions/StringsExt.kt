package com.datnguyen.a76.mealideal.core.appdesign.extensions

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.PluralsResource
import dev.icerock.moko.resources.StringResource
import dev.icerock.moko.resources.compose.localized
import dev.icerock.moko.resources.compose.stringResource
import dev.icerock.moko.resources.desc.ResourceFormatted
import dev.icerock.moko.resources.desc.StringDesc
import dev.icerock.moko.resources.format
import dev.icerock.moko.resources.compose.painterResource
import dev.icerock.moko.resources.compose.pluralStringResource

@Composable
fun appString(id: StringResource): String {
    return stringResource(id)
}

@Composable
fun appString(id: StringResource, vararg args: Any): String {
    return StringDesc.ResourceFormatted(
        id,
        *args.map { it.toString() }.toTypedArray()
    ).localized()
}

@Composable
fun appPlurals(id: PluralsResource, quantity: Int, vararg args: Any): String {
    return pluralStringResource(
        id,
        quantity,
        args
    )
}
