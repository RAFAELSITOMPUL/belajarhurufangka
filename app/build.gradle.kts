plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.belajarhurufangka"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.belajarhurufangka"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Core Android
    implementation ("androidx.core:core-ktx:1.12.0")
    implementation ("androidx.appcompat:appcompat:1.6.1")
    implementation ("com.google.android.material:material:1.11.0")
    implementation ("androidx.constraintlayout:constraintlayout:2.1.4")

    // RecyclerView untuk game huruf & angka
    implementation ("androidx.recyclerview:recyclerview:1.3.2")

    // CardView untuk kartu huruf / angka (opsional)
    implementation ("androidx.cardview:cardview:1.0.0")

    // Media3 ExoPlayer (Replacement for legacy ExoPlayer)
    implementation ("androidx.media3:media3-exoplayer:1.5.1")
    implementation ("androidx.media3:media3-ui:1.5.1")

    // Animasi ringan (opsional)
    implementation ("androidx.transition:transition:1.5.0")

    // Testing (opsional)
    testImplementation ("junit:junit:4.13.2")
    androidTestImplementation ("androidx.test.ext:junit:1.1.5")
    androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")
}
