plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.unilife_kt"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.unilife_kt"
        minSdk = 31
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }

}

dependencies {
    // Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // BOM (include ui, ui-graphics, tooling-preview, foundation-base, runtime, material)
    implementation(platform(libs.androidx.compose.bom))

    // Foundation (scroll, layout, gesture…)
    implementation("androidx.compose.foundation:foundation")

    // Material 3 + Extended Icons
    implementation(libs.androidx.material3)
    implementation("androidx.compose.material:material-icons-extended")

    // ViewModel in Compose
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.1")

    // Navigation, Coil & Retrofit
    implementation("androidx.navigation:navigation-compose:2.9.0")
    implementation("io.coil-kt:coil-compose:2.2.2")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // LiveData → State interop per Compose
    implementation("androidx.compose.runtime:runtime-livedata:1.4.3")
    implementation("com.google.zxing:core:3.5.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.4.0")    // per @Preview
    debugImplementation("androidx.compose.ui:ui-tooling:1.4.0")


    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)// JUnit per i test
    //testImplementation("junit:junit:4.13.2")

    // MockWebServer per simulare il web server
    testImplementation("com.squareup.okhttp3:mockwebserver:4.11.0")
    testImplementation("com.squareup.okhttp3:okhttp:4.11.0")

    // Coroutine Test per runTest
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")
}
