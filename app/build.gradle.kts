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
        versionCode = 11
        versionName = "2.0"
    }

    signingConfigs {
        getByName("debug") {
            storeFile = file("volumetile.keystore")
            storePassword = "volumetile"
            keyAlias = "volumetile"
            keyPassword = "volumetile"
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
