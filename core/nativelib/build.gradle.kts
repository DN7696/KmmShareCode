plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.nativelib"

    defaultConfig {
        externalNativeBuild {
            cmake {
                cppFlags("")
            }
        }
    }

    externalNativeBuild {
        cmake {
            // Link Cmake file
            // In android native we use this
            // But now in KMM it should be /androidMain/ instead of /main/
//            path("src/main/cpp/CMakeLists.txt")
            path("src/androidMain/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }
}
