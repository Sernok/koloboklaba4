plugins {
    alias(libs.plugins.android.application)
    // alias(libs.plugins.kotlin.android)   ← добавь, если используешь Kotlin в проекте
}

android {
    namespace = "com.example.kolobok"

    compileSdk = 36   // ← Android 16 (Baklava), текущий стабильный максимум

    defaultConfig {
        applicationId = "com.example.kolobok"
        minSdk = 24
        targetSdk = 36          // ← обязательно = compileSdk для новых приложений / обновлений в Play
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true      // ← если используешь View Binding (рекомендую вместо dataBinding)
        // dataBinding = true   ← включай только если действительно нужен Data Binding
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
        sourceCompatibility = JavaVersion.VERSION_17   // ← 2026 год, Java 17 — уже стандарт
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Опционально: если используешь Kotlin
    // kotlin {
    //     jvmToolchain(17)
    // }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Если используешь View Binding — ничего больше не надо
    // Если Data Binding — иногда требуется, но обычно хватает только buildFeatures
    // implementation(libs.databinding.runtime)  ← редко нужно явно

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}