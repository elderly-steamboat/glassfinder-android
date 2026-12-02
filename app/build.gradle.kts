import java.util.Properties

plugins {
    id("com.android.application")
}

// versionName from config/version.properties (changed by a person, in a PR).
// versionCode from CI: Jenkins passes -PversionCode=$BUILD_NUMBER, so every
// build uploaded to Play is higher than the last. Local builds use 1.
val versionProps = Properties().apply {
    rootProject.file("config/version.properties").inputStream().use { load(it) }
}
val ciVersionCode = (findProperty("versionCode") as String?)?.toInt() ?: 1

// Release signing comes from the environment (Jenkins credentials). Without
// it, assembleRelease still works but produces an unsigned APK.
val keystorePath: String? = System.getenv("ANDROID_KEYSTORE_PATH")

android {
    namespace = "com.ibrahim.glassfinder"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ibrahim.glassfinder"
        minSdk = 26
        targetSdk = 36
        versionCode = ciVersionCode
        versionName = versionProps.getProperty("versionName")
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (keystorePath != null) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("ANDROID_KEY_ALIAS")
                keyPassword = System.getenv("ANDROID_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            if (keystorePath != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = true
        warningsAsErrors = false
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    testImplementation("junit:junit:4.13.2")
}
