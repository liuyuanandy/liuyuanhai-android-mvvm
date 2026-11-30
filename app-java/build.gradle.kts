plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.liuyuanhai.mvvm.javaapp"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.liuyuanhai.mvvm.javaapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity)
    implementation(libs.androidx.lifecycle.livedata)
    implementation(libs.androidx.lifecycle.viewmodel)
}
