package com.datnguyen.a76.mealideal.core.presentation.extensions

import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.StringResource
import dev.icerock.moko.resources.compose.localized
import dev.icerock.moko.resources.compose.stringResource
import dev.icerock.moko.resources.desc.ResourceFormatted
import dev.icerock.moko.resources.desc.StringDesc
import dev.icerock.moko.resources.format

@Composable
fun appStringResource(id: StringResource): String {
    return stringResource(id)
}

@Composable
fun appStringResource(id: StringResource, vararg args: Any): String {
    return StringDesc.ResourceFormatted(
        id,
        *args.map { it.toString() }.toTypedArray()
    ).localized()
}


