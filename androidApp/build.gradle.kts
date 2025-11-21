plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.grd.simplerestapi.android"
    compileSdk  = 35
    defaultConfig {
        applicationId = "com.grd.simplerestapi.android"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        vectorDrawables { useSupportLibrary = true }
    }


    buildFeatures { compose = true }   
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"  
    }


    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }


    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(projects.shared)

    implementation(libs.androidx.activity.compose)
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)


    implementation("io.ktor:ktor-client-cio:3.1.1")
    implementation("io.ktor:ktor-client-logging:3.1.1")

    // Compose Navigation
    implementation(libs.navigation.compose)
    implementation(libs.navigation.runtime.ktx)


    debugImplementation(libs.compose.ui.tooling)
}
