plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlinx.serialization)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom.network"
version = "1.0.0"


kotlin {
    jvmToolchain(11)
    androidTarget()
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates(
            "com.devom",
            "network",
            version.toString()
        )
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.utils)
            implementation(libs.models)
            api(libs.kotlinx.coroutines.core)
            api(libs.ktor.client.core)
            api(libs.ktor.client.content.negotiation)
            api(libs.ktor.client.serialization)
            api(libs.ktor.client.logging)
            api(libs.coil.network.ktor)
            api(libs.ktor.serialization.kotlinx.json)
            implementation(libs.kermit)
            implementation(libs.multiplatformSettings)
            implementation(libs.multiplatform.settings.no.arg)

        }
        androidMain.dependencies {
            api(libs.ktor.client.okhttp)
        }
        iosMain.dependencies {
            api(libs.ktor.client.darwin)
        }

    }
}

android {
    namespace = "com.devom.network"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}