plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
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
            implementation(compose.ui)
            api(libs.coil.network.ktor)
        }
        androidMain.dependencies {
            implementation(libs.androidx.startup.runtime)
            implementation(libs.androidx.core.ktx)
//            implementation("com.github.wseemann:FFmpegMediaMetadataRetriever-core:1.0.21")
//            implementation("com.github.wseemann:FFmpegMediaMetadataRetriever-native:1.0.21")
            implementation("androidx.media3:media3-exoplayer:1.3.0")
            implementation("androidx.media3:media3-ui:1.3.0")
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