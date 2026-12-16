plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.volumetile"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.volumetile"
        minSdk = 29
        targetSdk = 34
        versionCode = 6
        versionName = "1.5"
    }

    signingConfigs {
        getByName("debug") {
            storeFile = file("volumetile.keystore")
            storePassword = System.getenv("KEYSTORE_PASSWORD") ?: "volumetile"
            keyAlias = "volumetile"
            keyPassword = System.getenv("KEY_PASSWORD") ?: "volumetile"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
