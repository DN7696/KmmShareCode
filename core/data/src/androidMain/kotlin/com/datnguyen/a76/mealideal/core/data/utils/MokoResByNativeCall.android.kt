package com.datnguyen.a76.mealideal.core.data.utils

import android.content.Context
import dev.icerock.moko.resources.FileResource
import dev.icerock.moko.resources.desc.StringDesc

actual class MokoResByNativeCall(
    private val context: Context
) {
    actual fun getString(stringDesc: StringDesc): String {
        return stringDesc.toString(context)
    }

    actual fun getFileAsText(fileResource: FileResource): String {
        return fileResource.readText(context)
    }
}