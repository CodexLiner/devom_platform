plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    id("com.vanniktech.maven.publish") version "0.32.0"
}

group = "com.devom.core.utils"
version = "1.0.0"

kotlin {
    androidTarget()
    jvmToolchain(11)
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates("com.devom.core", "utils" ,version.toString())
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.datetime)
        }
        androidMain.dependencies {
            implementation(libs.androidx.startup.runtime)
            implementation(libs.androidx.core.ktx)
        }
        iosMain.dependencies {

        }

    }
}

android {
    namespace = "com.devom.core.utils"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}