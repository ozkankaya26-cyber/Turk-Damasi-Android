plugins {
    id("com.android.application")
}

android {
    namespace = "com.ozkankaya26.turkdama"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ozkankaya26.turkdama"
        minSdk = 23
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = false
        }
    }
}
