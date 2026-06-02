import java.util.Properties
import java.io.FileInputStream

val flutterRoot = localProperties("flutter.sdk")
val flutterVersionCode = localProperties("flutter.versionCode")
val flutterVersionName = localProperties("flutter.versionName")

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.delete_app"
    compileSdk = 34

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    defaultConfig {
        applicationId = "com.example.delete_app"
        minSdk = 24
        targetSdk = 34
        versionCode = flutterVersionCode.toInt()
        versionName = flutterVersionName
        
        // 🛠️ FILTRO CRÍTICO: Força o Gradle a compilar os motores do Celular (ARM) e do Emulador (x86_64)
        ndk.abiFilters.addAll(setOf("armeabi-v7a", "arm64-v8a", "x86_64"))
    }

    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
}

fun localProperties(key: String): String {
    val properties = Properties()
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        properties.load(FileInputStream(localPropertiesFile))
    }
    return properties.getProperty(key) ?: ""
}