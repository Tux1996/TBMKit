plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.dokka)
}

android {
    namespace = "com.techbymoe.tbmkit"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures {
        compose = true
    }

    publishing {
        singleVariant("release")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

// :tbmkit is the single public entry point developers depend on:
// implementation("com.techbymoe:tbmkit:1.0.0"). It re-exports every
// feature module as an `api` dependency so consumers get the whole
// library from one artifact, while each feature module also stays
// independently importable.
dependencies {
    api(project(":tbmkit-core"))
    api(project(":tbmkit-controls"))
    api(project(":tbmkit-inputs"))
    api(project(":tbmkit-navigation"))
    api(project(":tbmkit-containers"))
    api(project(":tbmkit-presentation"))
    api(project(":tbmkit-indicators"))
    api(project(":tbmkit-graphics"))
    api(project(":tbmkit-effects"))
    api(project(":tbmkit-animations"))
    api(project(":tbmkit-icons"))

    // Phase 8: aggregate every feature module's public API (plus the
    // test-utilities module, which isn't re-exported above but is still
    // public-facing — see tbmkit-testing's own module doc) into one
    // combined Dokka HTML site rather than 12 separate ones.
    dokka(project(":tbmkit-core"))
    dokka(project(":tbmkit-controls"))
    dokka(project(":tbmkit-inputs"))
    dokka(project(":tbmkit-navigation"))
    dokka(project(":tbmkit-containers"))
    dokka(project(":tbmkit-presentation"))
    dokka(project(":tbmkit-indicators"))
    dokka(project(":tbmkit-graphics"))
    dokka(project(":tbmkit-effects"))
    dokka(project(":tbmkit-animations"))
    dokka(project(":tbmkit-icons"))
    dokka(project(":tbmkit-testing"))
}

dokka {
    dokkaPublications.html {
        moduleName.set("TBMKit")
        outputDirectory.set(layout.buildDirectory.dir("dokka-html"))
    }
}
