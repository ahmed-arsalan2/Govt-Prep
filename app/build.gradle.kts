// Applies the Android Application plugin using Version Catalog alias.
// This means the plugin version is defined inside libs.versions.toml.
plugins {
    alias(libs.plugins.android.application)
}

android {

    // Defines the namespace used for generated R class and BuildConfig.
    // Required in modern Android Gradle Plugin versions.
    namespace = "com.example.learningsession1"

    // Specifies the Android SDK version used to compile the app.
    // Determines which APIs are available at compile time.
    compileSdk {
        version = release(36)   // Compiling against API level 36
    }

    defaultConfig {

        // Unique identifier for the application package.
        // Used by Android system and Play Store.
        applicationId = "com.example.learningsession1"

        // Minimum Android API level required to install this app.
        // API 24 = Android 7.0 (Nougat)
        minSdk = 24

        // Target Android version the app is optimized and tested for.
        // Influences runtime behavior changes and permission handling.
        targetSdk = 36

        // Internal version number (must increment for Play Store updates).
        versionCode = 1

        // User-visible version name.
        versionName = "1.0"

        // Specifies the test runner for instrumented (device/emulator) tests.
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        // Configuration for release build (used for production APK/AAB).
        release {

            // Disables code shrinking and obfuscation.
            // In production apps, this is typically set to true.
            isMinifyEnabled = false

            // Specifies ProGuard/R8 configuration files.
            // Default optimized rules + your custom rules.
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Defines Java language compatibility.
    // Enables modern Java 11 features.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
dependencies {
    // AndroidX
    implementation ("androidx.appcompat:appcompat:1.6.1")
    implementation ("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation ("androidx.coordinatorlayout:coordinatorlayout:1.2.0")
    implementation ("androidx.recyclerview:recyclerview:1.3.2")
    implementation ("androidx.cardview:cardview:1.0.0")

    // Material Components (required for FAB, Button styles, themes)
    implementation ("com.google.android.material:material:1.11.0")

    // Testing
    testImplementation ("junit:junit:4.13.2")
    androidTestImplementation ("androidx.test.ext:junit:1.1.5")
    androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")
}