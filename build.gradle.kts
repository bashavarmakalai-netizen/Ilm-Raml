plugins {
    id("com.android.application") version "8.5.2"
    id("org.jetbrains.kotlin.android") version "1.9.24"
}

android {
    namespace = "com.example.raml"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.raml"
        minSdk = 24
        targetSdk = 34
        versionCode = 2
        versionName = "2.0.0"
        val apiBase = providers.gradleProperty("RAML_API_BASE_URL").orElse("https://YOUR_BACKEND_HOST").get()
        buildConfigField("String", "RAML_API_BASE_URL", "\"$apiBase\"")
    }
    buildFeatures { compose = true; buildConfig = true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // MainActivity launches the AI request from a Compose coroutine.
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}
