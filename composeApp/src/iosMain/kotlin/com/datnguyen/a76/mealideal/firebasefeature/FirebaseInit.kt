package com.datnguyen.a76.mealideal.firebasefeature

import androidx.compose.runtime.getValue
import cocoapods.FirebaseCore.FIRApp
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSBundle
import cocoapods.FirebaseCore.FIROptions
import cocoapods.FirebaseCrashlytics.FIRCrashlytics
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.firebasefeature.FirebaseInit
import dev.icerock.moko.resources.compose.readTextAsState
import kotlinx.cinterop.ObjCClass
import kotlinx.cinterop.*
import platform.Foundation.*
import platform.objc.*


@OptIn(ExperimentalForeignApi::class)
object FirebaseInit {

    fun init() {
        println("=== Comprehensive Firebase Init ===")
        val mokoResNative =  MokoResByNativeCall()
        val firebaseContentText = mokoResNative.getFileAsText(SharedRes.files.GoogleService_Info_plist)

        val tempPlistPath = writeTempPlistFile(firebaseContentText)


        if (tempPlistPath != null) {
            val options = FIROptions(contentsOfFile = tempPlistPath)
            FIRApp.configureWithOptions(options)
            FIRCrashlytics.initialize()
            println("✅ Firebase configured from temporary plist!")

            // Clean up temp file
            cleanupTempFile(tempPlistPath)

            val app = FIRApp.defaultApp()
            if (app != null) {
                println("✅ Firebase configured successfully")
                println("📱 App name: ${app.name}")
                true
            } else {
                println("❌ Firebase configuration failed")
                false
            }

        } else {
            println("❌ Failed to create temporary plist file")
            initializeFirebaseDefault()
        }
    }


    private fun initializeFirebaseDefault() {
        try {
            // Default Firebase configuration
            FIRApp.configure()
            println("⚠️ Firebase configured with default settings")

        } catch (e: Exception) {
            println("❌ Error with default Firebase configuration: ${e.message}")
        }
    }

    private fun writeTempPlistFile(content: String): String? {
        val tempDir = NSTemporaryDirectory()
        val tempPath = "${tempDir}GoogleService-Info-temp.plist"

        val nsString = NSString.create(string = content)
        val success = nsString.writeToFile(
            path = tempPath,
            atomically = true,
            encoding = NSUTF8StringEncoding,
            error = null
        )

        return if (success) tempPath else null
    }

    private fun cleanupTempFile(path: String) {
        NSFileManager.defaultManager.removeItemAtPath(path, error = null)
    }
}