plugins {
    // AGP 9.x menyediakan dukungan Kotlin bawaan, sama seperti project Rania_P3.
    alias(libs.plugins.android.application)
    // MATERI BARU 7: plugin KSP untuk Room Database.
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.rania_p3"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.wellnest.rania"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.material)

    // MATERI BARU 5 & 6 - dependency yang sama dengan Rania_P3.zip pertemuan 10.
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")


    // MATERI BARU 7: sama seperti modul NoteEntity/NoteDao/AppDatabase.
    // Modul memakai Room 2.8.4; runtime dan compiler harus berversi sama.
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.room:room-ktx:2.8.4")
    ksp("androidx.room:room-compiler:2.8.4")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
