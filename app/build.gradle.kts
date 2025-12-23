plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.serialization)  // Add this line
}


android {
    namespace = "com.sahil.freshcart"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.sahil.freshcart"
        minSdk = 23
        targetSdk = 36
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
    kotlinOptions {
        jvmTarget = "11"
    }
}
dependencies {
    implementation(libs.material)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.kotlinx.serialization.json) // Add this line



    // ✅ Supabase Kotlin SDK (WORKING VERSIONS)
    implementation("io.github.jan-tennert.supabase:postgrest-kt:2.3.0")
    implementation("io.github.jan-tennert.supabase:gotrue-kt:2.3.0")
    implementation("io.github.jan-tennert.supabase:storage-kt:2.3.0")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.6")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.6")

    // RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Image loading
    implementation("io.coil-kt:coil:2.6.0")


        // Add the Supabase BOM to manage versions
        implementation(platform("io.github.jan-tennert.supabase:bom:3.0.1")) // Note: 3.0.1 is newer, but sticking to your 2.x range is safer if you prefer: "2.6.1"

        // Core Supabase Client (This contains createSupabaseClient)
        implementation("io.github.jan-tennert.supabase:supabase-kt")

        // Modules (No version number needed if using BOM)
        implementation("io.github.jan-tennert.supabase:postgrest-kt")
        implementation("io.github.jan-tennert.supabase:auth-kt") // NOTE: gotrue-kt was renamed to auth-kt in newer versions
        implementation("io.github.jan-tennert.supabase:storage-kt")
    implementation(libs.androidx.recyclerview)
    implementation("io.ktor:ktor-client-core:3.0.1")


}