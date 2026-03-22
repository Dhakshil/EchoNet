plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.echonet"
    compileSdk = 36


    defaultConfig {
        applicationId = "com.example.echonet"
        minSdk = 24
        targetSdk = 36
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
        viewBinding = true
        // viewBinding = still needed for MainActivity (shell)
        compose = true
        // compose = true → turns on Jetpack Compose support
    }

}

dependencies {

    // --- EXISTING (don't remove these) ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    // --- COMPOSE (new additions) ---
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.navigation:navigation-compose:2.8.9")
    // "bom" = Bill of Materials
    // it manages ALL compose library versions together
    // you don't need to specify versions individually after this

    implementation("androidx.compose.ui:ui")
    // core Compose UI engine

    implementation("androidx.compose.ui:ui-tooling-preview")
    // lets you preview Compose screens in Android Studio

    implementation("androidx.compose.material3:material3")
    // Material Design 3 components for Compose
    // gives us Cards, Buttons, Text, etc. with modern styling

    implementation("androidx.activity:activity-compose:1.9.0")
    // needed to use Compose inside Activities

    implementation("androidx.compose.foundation:foundation")
    // gives us basic layout building blocks
    // Column, Row, Box, LazyColumn, etc.

    debugImplementation("androidx.compose.ui:ui-tooling")
    // only included in debug builds
    // powers the preview panel in Android Studio

    // --- TESTING (already there) ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    // Firebase dependencies
    implementation(platform("com.google.firebase:firebase-bom:34.10.0"))
//    implementation("com.google.firebase:firebase-analytics")
}
