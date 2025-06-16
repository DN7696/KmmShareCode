import com.codingfeline.buildkonfig.compiler.FieldSpec
import java.util.Properties

plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
    id("com.codingfeline.buildkonfig")
}

kotlin {
    buildkonfig {
        packageName = "com.datnguyen.a76.mealideal.config"
        exposeObjectWithName = "AppPublicConfig"
        // default config is required
        defaultConfigs {
            buildConfigField(FieldSpec.Type.LONG, "REMOTE_CONFIG_MIN_INTERVAL_FETCH", (3600 * 24).toString())
        }

        defaultConfigs("dev") {
            val apiKey: String = getLocalProperty("MY_API_KEY_DEV")
            buildConfigField(FieldSpec.Type.STRING, "MY_API_KEY_DEV", apiKey)
            buildConfigField(FieldSpec.Type.BOOLEAN, "IS_DEBUG", true.toString())
            buildConfigField(FieldSpec.Type.STRING, "GOOGLE_SIGN_IN_CLIENT_ID", getLocalProperty("GOOGLE_SIGN_IN_CLIENT_ID_DEBUG"))
            buildConfigField(FieldSpec.Type.STRING, "AI_KEY", getLocalProperty("AI_KEY"))
            buildConfigField(FieldSpec.Type.STRING, "WEATHER_KEY", getLocalProperty("WEATHER_KEY"))
            buildConfigField(FieldSpec.Type.STRING, "ADS_BANNER_TEST", getLocalProperty("ADS_BANNER_TEST"))
            buildConfigField(FieldSpec.Type.STRING, "ADS_INTERSTITIAL_TEST", getLocalProperty("ADS_INTERSTITIAL_TEST"))
            buildConfigField(FieldSpec.Type.STRING, "ADS_REWARDS_TEST", getLocalProperty("ADS_REWARDS_TEST"))
        }

        defaultConfigs("release") {
            val apiKey: String = getLocalProperty("MY_API_KEY_PRO")
            buildConfigField(FieldSpec.Type.STRING, "MY_API_KEY_PRO", apiKey)
            buildConfigField(FieldSpec.Type.BOOLEAN, "IS_DEBUG", false.toString())
            buildConfigField(FieldSpec.Type.STRING, "GOOGLE_SIGN_IN_CLIENT_ID", getLocalProperty("GOOGLE_SIGN_IN_CLIENT_ID_RELEASE"))
            buildConfigField(FieldSpec.Type.STRING, "AI_KEY", getLocalProperty("AI_KEY"))
            buildConfigField(FieldSpec.Type.STRING, "WEATHER_KEY", getLocalProperty("WEATHER_KEY"))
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