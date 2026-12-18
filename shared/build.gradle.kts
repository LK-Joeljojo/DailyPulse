import java.util.Properties
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization") version "1.9.20"
    alias(libs.plugins.sqlDelight)
    id("com.codingfeline.buildkonfig") version "0.15.1"
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions {
                jvmTarget = "1.8"
            }
        }
    }
    
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach {
        it.binaries.framework {
            baseName = "shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            // Ktor Client
            implementation(libs.ktor.client.core)

            // Négociation des formats HTTP
            implementation(libs.ktor.client.content.negotiation)

            // Intégration JSON
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.kotlinx.datetime)

            implementation(libs.koin.core)
            implementation(libs.sql.coroutines.extensions)

        }
        androidMain.dependencies {
            implementation(libs.androidx.lifecycle.viewmodel.ktx)
            // Moteur Ktor Android
            implementation(libs.ktor.client.android)
            implementation(libs.sql.android.driver)

        }
        iosMain.dependencies {

            // Moteur Ktor iOS
            implementation(libs.ktor.client.darwin)
            implementation(libs.sql.native.driver)

        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

android {
    namespace = "com.lbb.dailypulse"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

sqldelight {
    databases {
        create(
            name = "DailyPulseDatabase"
        ){
            packageName.set("com.lbb.dailypulse.db")
        }
    }
}
val localProps = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use { load(it) }
}

buildkonfig {
    packageName = "com.lbb.dailypulse"
    defaultConfigs {
        buildConfigField(STRING, "NEWS_API_KEY", localProps.getProperty("NEWS_API_KEY") ?: "")
    }
}
