package com.datnguyen.a76.mealideal.core.data.utils

import dev.icerock.moko.resources.FileResource
import dev.icerock.moko.resources.desc.StringDesc

actual class MokoResByNativeCall {
    actual fun getString(stringDesc: StringDesc): String {
        return stringDesc.localized()
    }
    actual fun getFileAsText(fileResource: FileResource): String {
        return fileResource.readText()
    }
}