plugins {
    id("com.datnguyen.a76.mealideal.plugins.application")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.feature.auth.presentation)
            implementation(projects.core.nativelib)

            // Limitation: Hiện tại cái này chưa đưa vào plugin được
            // Dòng viết ở đây nó = depend + generate Res behind the scene
            // import mealideal.composeapp.generated.resources.Res
            // import mealideal.composeapp.generated.resources.compose_multiplatform
            // Trong plugin ta mới chỉ đảm bảo được phần dependences thôi
            // implementation(libs.findLibrary("compose-components-resources").get())
            // THIẾU PHẦN GENERATE CODE -> chưa làm đc
            implementation(compose.components.resources)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal"
}
