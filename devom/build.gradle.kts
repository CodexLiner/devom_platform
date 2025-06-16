plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom"
version = "1.0.0"

kotlin {
    jvmToolchain(11)
    androidTarget()
    iosX64()
    iosArm64()
    iosSimulatorArm64()
    mavenPublishing {
        coordinates(
            group.toString(),
            "platform",
            version.toString()
        )
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.utils)
            implementation(libs.models)
            implementation(libs.domain)
            implementation(libs.network)

        }
        androidMain.dependencies {

        }
        iosMain.dependencies {

        }

    }
}

android {
    namespace = "com.devom"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}