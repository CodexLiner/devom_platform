plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom.domain"
version = "1.0.0"

kotlin {
    androidTarget()
    jvmToolchain(11)
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates(
            "com.devom",
            "domain",
            version.toString()
        )
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.repository)
            implementation(libs.utils)
            implementation(libs.models)
            implementation(libs.network)
        }
        androidMain.dependencies {

        }
        iosMain.dependencies {

        }

    }
}

android {
    namespace = "com.devom.domain"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}