plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.compose)
}

android {
  namespace = "dev.tberghuis.customtiles"
  compileSdk {
    version = release(37) {
      minorApiLevel = 1
    }
  }

  defaultConfig {
    applicationId = "dev.tberghuis.customtiles"
    minSdk = 28
    targetSdk = 34
    versionCode = 7
    versionName = "1.3.3"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    vectorDrawables {
      useSupportLibrary = true
    }
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  packaging {
    resources {
      excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
  }
}

//kotlin {
//  compilerOptions {
//    jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8
//  }
//}

dependencies {
  val composeBom = platform(libs.androidx.compose.bom)
  implementation(composeBom)
  androidTestImplementation(composeBom)
  debugImplementation(composeBom)

  implementation(libs.androidx.core.ktx)
  implementation(libs.play.services.wearable)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.lifecycle.viewModelCompose)
  implementation(libs.kotlinx.coroutines.play.services)
  implementation(libs.androidx.dataStore.preferences)

  debugImplementation(libs.androidx.compose.ui.tooling)
  debugImplementation(libs.androidx.compose.ui.test.manifest)

  androidTestImplementation(libs.androidx.compose.ui.test.junit4)

  // todo do i comment this out???
//    wearApp project(":wear")
}