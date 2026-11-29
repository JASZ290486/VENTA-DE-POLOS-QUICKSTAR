plugins {
    id("com.android.application")
}

android {
    namespace = "pe.polos.ventas"
    compileSdk = 35

    defaultConfig {
        applicationId = "pe.polos.ventas"
        minSdk = 24          // Android 7.0 o superior
        targetSdk = 35
        versionCode = 3
        versionName = "3.0"
    }

    // Llave fija: así las actualizaciones se instalan encima sin perder las ventas guardadas.
    signingConfigs {
        create("ventas") {
            storeFile = file("ventaspolos.keystore")
            storePassword = "ventaspolos"
            keyAlias = "ventaspolos"
            keyPassword = "ventaspolos"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("ventas")
        }
        debug {
            signingConfig = signingConfigs.getByName("ventas")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.core:core:1.13.1")
    implementation("androidx.webkit:webkit:1.12.1")
}
