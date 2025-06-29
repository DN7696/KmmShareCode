plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            // Limitation: Hiện tại cái này chưa đưa vào plugin được
            // Dòng viết ở đây nó = depend + generate Res behind the scene
            // import mealideal.composeapp.generated.resources.Res
            // import mealideal.composeapp.generated.resources.compose_multiplatform
            // Trong plugin ta mới chỉ đảm bảo được phần dependences thôi
            // implementation(libs.findLibrary("compose-components-resources").get())
            // THIẾU PHẦN GENERATE CODE -> chưa làm đc
            implementation(compose.components.resources)

            implementation(projects.feature.auth.domain)
            implementation(projects.feature.auth.data)
            implementation(projects.core.presentation)
            implementation(projects.core.appdesign)
            implementation(projects.core.navigation)
            implementation(projects.core.appfirebase)
        }

        androidMain.dependencies {
            implementation(libs.firebase.android.google.auth)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.auth.presentation"
}
dependencies {
    implementation(libs.androidx.ui.android)
    implementation(libs.androidx.material3.android)
}

