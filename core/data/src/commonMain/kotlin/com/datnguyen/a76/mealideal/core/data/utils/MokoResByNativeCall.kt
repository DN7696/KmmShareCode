package com.datnguyen.a76.mealideal.core.data.utils

import dev.icerock.moko.resources.FileResource
import dev.icerock.moko.resources.desc.StringDesc

/**
 * Neu o UI -> dung commonCode appString() la xong
 * Nhung neu muon call string o data layer -> buoc phai call native side
 * vi appString() la composable func
 */
expect class MokoResByNativeCall {
    fun getString(stringDesc: StringDesc): String
    fun getFileAsText(fileResource: FileResource): String
}