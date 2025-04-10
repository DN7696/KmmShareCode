import com.codingfeline.buildkonfig.compiler.FieldSpec
import java.util.Properties

plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
    id("com.codingfeline.buildkonfig")
}

kotlin {
    buildkonfig {
        packageName = "com.datnguyen.a76.mealideal.config"

        // default config is required
        defaultConfigs {
        }

        defaultConfigs("dev") {
            val apiKey: String = getLocalProperty("MY_API_KEY_DEV")
            buildConfigField(FieldSpec.Type.STRING, "MY_API_KEY_DEV", apiKey)
        }

        defaultConfigs("release") {
            val apiKey: String = getLocalProperty("MY_API_KEY_PRO")
            buildConfigField(FieldSpec.Type.STRING, "MY_API_KEY_PRO", apiKey)
        }

//        targetConfigs {
//            android {
//            }
//
//            ios {
//            }
//        }
//        targetConfigs("release") {
//            ios {
//            }
//        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.config"
}

fun getLocalProperty(key: String, file: File = rootProject.file("local.properties")): String {
    val properties = Properties()
    properties.load(file.inputStream())
    return properties.getProperty(key)
}