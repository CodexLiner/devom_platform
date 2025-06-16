plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlinx.serialization)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom.core.models"
version = "1.0.0"


kotlin {
    androidTarget()
    jvmToolchain(11)
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates("com.devom.core", "models", version.toString())
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)


        }
        androidMain.dependencies {

        }
        iosMain.dependencies {

        }

    }
}

android {
    namespace = "com.devom.core"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}