import java.util.Properties
import java.io.FileInputStream

plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

// ✅ THÊM: Đọc thông tin keystore từ key.properties
val keystorePropertiesFile = rootProject.file("key.properties")
val keystoreProperties = Properties()

if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(keystorePropertiesFile.inputStream())
}

android {
    namespace = "com.hoangangiang.german_quote"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        // ✅ FIX: Enable core library desugaring
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    // ✅ THÊM: Cấu hình signing với keystore
    signingConfigs {
        create("release") {
            keyAlias = keystoreProperties["keyAlias"] as String
            keyPassword = keystoreProperties["keyPassword"] as String
            storeFile = file(keystoreProperties["storeFile"] as String)
            storePassword = keystoreProperties["storePassword"] as String
        }
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.hoangangiang.german_quote"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        //minSdk = flutter.minSdkVersion
        minSdk = flutter.minSdkVersion  // ✅ FIX: Set minimum để desugaring hoạt động
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
        // 🎯 ADDED: MultiDex support (if needed for Google Play Services)
        multiDexEnabled = true
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            // De debug khi lap trinh, de release khi upload len play
            //signingConfig = signingConfigs.getByName("debug")
            signingConfig = signingConfigs.getByName("release")

            // Tùy chọn: Tối ưu hóa code (giảm kích thước app)
            //isMinifyEnabled = true
            isShrinkResources = true
        }
    }
}


flutter {
    source = "../.."
}

dependencies {
    // ✅ FIX: Thêm core library desugaring dependency
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
    // ✅ MultiDex support
    implementation("androidx.multidex:multidex:2.0.1")
    // 🎯 FIXED: Kotlin DSL syntax with parentheses
    implementation("com.google.android.gms:play-services-ads:23.0.0")
}
