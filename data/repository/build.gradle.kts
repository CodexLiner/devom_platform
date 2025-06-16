plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom.data.repository"
version = "1.0.0"

kotlin {
    androidTarget()
    jvmToolchain(11)
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates("com.devom.data" , "repository" , version.toString())
        repositories {
            google()
            mavenCentral()
            mavenLocal()
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.utils)
            implementation(libs.models)
            implementation(libs.cache)
            implementation(libs.server)

            implementation(libs.kotlinx.coroutines.core)
        }
        androidMain.dependencies {

        }
        iosMain.dependencies {

        }

    }
}

android {
    namespace = "com.devom.data.repository"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}