import com.android.build.api.variant.ApplicationVariant

plugins {
    id("com.android.application")
    kotlin("plugin.serialization") version "1.9.22"
}

android {
    compileSdk = 34

    defaultConfig {
        applicationId = "com.dearboy9x9.keyvn"
        minSdk = 26  // Android 8.0 - tương thích OPPO A5s
        targetSdk = 34
        versionCode = 1500
        versionName = "1.5.0"
        ndk {
            abiFilters.clear()
            abiFilters.addAll(listOf("arm64-v8a", "armeabi-v7a"))  // Hỗ trợ cả 32-bit và 64-bit
        }
        proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
        }
        debug {
            isMinifyEnabled = true
            isDebuggable = true
            applicationIdSuffix = ".debug"
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    externalNativeBuild {
        ndkBuild {
            path = File("src/main/jni/Android.mk")
        }
    }
    ndkVersion = "25.2.9519653"

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    namespace = "com.dearboy9x9.keyvn"
    lint {
        abortOnError = false
    }
}

dependencies {
    // androidx - phiên bản tương thích Android 8.0+
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.autofill:autofill:1.1.0")
    implementation("androidx.viewpager2:viewpager2:1.0.0")

    // kotlin
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.2")

    // compose - BOM 2024.02.00 tương thích minSdk 26
    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // test
    testImplementation(kotlin("test"))
    testImplementation("junit:junit:4.13.2")
}
