plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.sqlDelight)
    id("com.vanniktech.maven.publish") version "0.32.0"

}

sqldelight {
    databases {
        create("LocalCacheDatabase") {
            packageName.set("com.devom")
            srcDirs("src/commonMain/kotlin/sqldelight")
        }
    }
}

group = "com.devom.data.cache"
version = "1.0.0"

kotlin {
    androidTarget()
    jvmToolchain(11)
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    mavenPublishing {
        coordinates("com.devom.data", "cache", version.toString())
        repositories {
            google()
            mavenCentral()
            mavenLocal()
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            api(libs.ktor.serialization.kotlinx.json)
            implementation(libs.utils)
            implementation(libs.models)
            implementation(libs.coroutines.extensions)
        }
        androidMain.dependencies {
            implementation(libs.sqlDelight.driver.android)
            implementation(libs.androidx.startup.runtime)
        }
        iosMain.dependencies {
            implementation(libs.sqlDelight.driver.native)
        }


    }
}

android {
    namespace = "com.devom.data.cache"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
    }
}