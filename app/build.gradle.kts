import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrains.kotlin.serialization)
    alias(libs.plugins.ksp)
}

val versionPropsFile = rootProject.file("version.properties")
val versionProps = Properties().apply {
    if (versionPropsFile.exists()) {
        load(FileInputStream(versionPropsFile))
    } else {
        setProperty("VERSION_CODE", "27")
        setProperty("VERSION_MAJOR", "2")
        setProperty("VERSION_MINOR", "3")
        setProperty("VERSION_PATCH", "10")
        setProperty("VERSION_CLASSIFIER", "beta")
    }
}

val isReleaseTaskRequested = gradle.startParameter.taskNames.any {
    it.contains("assembleRelease", ignoreCase = true) || it.contains("bundleRelease", ignoreCase = true)
}

var rawVersionCode = (versionProps.getProperty("VERSION_CODE") ?: "27").toInt()
if (isReleaseTaskRequested) {
    rawVersionCode += 1
    versionProps.setProperty("VERSION_CODE", rawVersionCode.toString())
    versionPropsFile.outputStream().use { stream ->
        versionProps.store(stream, "Auto-incremented on Release build")
    }
}

val currentVersionCode = rawVersionCode
val major = versionProps.getProperty("VERSION_MAJOR") ?: "2"
val minor = versionProps.getProperty("VERSION_MINOR") ?: "3"
val patch = versionProps.getProperty("VERSION_PATCH") ?: "10"
val classifier = versionProps.getProperty("VERSION_CLASSIFIER") ?: ""

val currentVersionName = buildString {
    append("$major.$minor.$patch")
    if (classifier.isNotEmpty()) {
        append(".$classifier")
    }
}

android {
    namespace = "com.techfox.weyoung"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.techfox.weyoung"
        minSdk = 33
        targetSdk = 37
        versionCode = currentVersionCode
        versionName = currentVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        proguardFiles("proguard-rules.pro")
    }

    buildTypes {
        release {
            optimization {
                enable = true
            }
        }
        debug {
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
        compose = true
    }
    compileSdkMinor = 2
    buildToolsVersion = "37.0.0"
}

fun saveVersionProps(props: Properties) {
    versionPropsFile.outputStream().use { stream ->
        props.store(stream, "Auto-generated version properties")
    }
}

tasks.register("incrementVersionCode") {
    group = "versioning"
    description = "Increments the versionCode by 1"
    notCompatibleWithConfigurationCache("Mutates version properties file")
    doLast {
        val code = ((versionProps.getProperty("VERSION_CODE") ?: "27").toInt()) + 1
        versionProps.setProperty("VERSION_CODE", code.toString())
        saveVersionProps(versionProps)
        println("VersionCode incremented to: $code")
    }
}

tasks.register("bumpPatch") {
    group = "versioning"
    description = "Increments patch version (e.g., 2.3.10 -> 2.3.11) and versionCode"
    notCompatibleWithConfigurationCache("Mutates version properties file")
    doLast {
        val p = (versionProps.getProperty("VERSION_PATCH") ?: "0").toInt() + 1
        val c = (versionProps.getProperty("VERSION_CODE") ?: "27").toInt() + 1
        versionProps.setProperty("VERSION_PATCH", p.toString())
        versionProps.setProperty("VERSION_CODE", c.toString())
        saveVersionProps(versionProps)
        val newV = "${versionProps.getProperty("VERSION_MAJOR")}.${versionProps.getProperty("VERSION_MINOR")}.$p.${versionProps.getProperty("VERSION_CLASSIFIER")}".trimEnd('.')
        println("Bumped Patch version to: $newV (versionCode: $c)")
    }
}

tasks.register("bumpMinor") {
    group = "versioning"
    description = "Increments minor version (e.g., 2.3.10 -> 2.4.0) and versionCode"
    notCompatibleWithConfigurationCache("Mutates version properties file")
    doLast {
        val m = (versionProps.getProperty("VERSION_MINOR") ?: "0").toInt() + 1
        val c = (versionProps.getProperty("VERSION_CODE") ?: "27").toInt() + 1
        versionProps.setProperty("VERSION_MINOR", m.toString())
        versionProps.setProperty("VERSION_PATCH", "0")
        versionProps.setProperty("VERSION_CODE", c.toString())
        saveVersionProps(versionProps)
        val newV = "${versionProps.getProperty("VERSION_MAJOR")}.$m.0.${versionProps.getProperty("VERSION_CLASSIFIER")}".trimEnd('.')
        println("Bumped Minor version to: $newV (versionCode: $c)")
    }
}

tasks.register("bumpMajor") {
    group = "versioning"
    description = "Increments major version (e.g., 2.3.10 -> 3.0.0) and versionCode"
    notCompatibleWithConfigurationCache("Mutates version properties file")
    doLast {
        val maj = (versionProps.getProperty("VERSION_MAJOR") ?: "0").toInt() + 1
        val c = (versionProps.getProperty("VERSION_CODE") ?: "27").toInt() + 1
        versionProps.setProperty("VERSION_MAJOR", maj.toString())
        versionProps.setProperty("VERSION_MINOR", "0")
        versionProps.setProperty("VERSION_PATCH", "0")
        versionProps.setProperty("VERSION_CODE", c.toString())
        saveVersionProps(versionProps)
        val newV = "$maj.0.0.${versionProps.getProperty("VERSION_CLASSIFIER")}".trimEnd('.')
        println("Bumped Major version to: $newV (versionCode: $c)")
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.kotlinx.serialization.core)

    // Network (OkHttp, Retrofit)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.okhttp.dnsoverhttps)

    //Ketch & WorkManager
    implementation(libs.ketch)
    implementation(libs.androidx.work.runtime.ktx)

    // Jetpack DataStore
    implementation(libs.datastore.preferences)

    // Room 3 Database
    implementation(libs.androidx.room3.runtime)
    ksp(libs.androidx.room3.compiler)

    // Coil Image Loading
    implementation(libs.coil.compose)
    implementation(libs.coil.gif)
    implementation(libs.coil.video)
    // AppCompat needed as supertype of PhotoView
    implementation(libs.androidx.appcompat)

    // PhotoView and ViewPager dependencies for native MediaViewer
    implementation(libs.photoview)
    implementation(libs.androidx.viewpager2)
    implementation(libs.androidx.recyclerview)

    // Media3 ExoPlayer
    implementation(libs.media3.exoplayer)
    implementation(libs.media3.exoplayer.dash)
    implementation(libs.media3.exoplayer.hls)
    implementation(libs.media3.ui)
    implementation(libs.media3.ui.compose.material3)
    implementation(libs.media3.session)
    implementation(libs.media3.common)
    implementation(libs.media3.datasource)
    implementation(libs.media3.datasource.okhttp)
    implementation(libs.androidx.media)

    implementation(libs.shapes.android)
    implementation(libs.backdrop)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockito.core)
    testImplementation(libs.okhttp.mockwebserver)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation(libs.androidx.browser)

    // Squircle Shape Library
    implementation(libs.squircle.shape)

    // Lottie Compose
    implementation(libs.lottie.compose)

    // Shimmer
    implementation(libs.compose.shimmer)

    // Seeker (from mpvRx)
    implementation(libs.seeker)
    implementation(libs.kotlinx.immutable.collections)

    // Vico Chart Library
    implementation(libs.vico.compose)
    implementation(libs.vico.compose.m2)
    implementation(libs.vico.compose.m3)
    implementation(libs.vico.compose.glance)

    implementation(libs.prettytime)

    //Haze
    implementation(libs.haze)
    implementation(libs.haze.blur)
    implementation(libs.haze.blur.materials)
    implementation(libs.haze.blur.material3)
    implementation(libs.haze.glass)

    implementation(libs.orbmotion)

    implementation(libs.composecollapsingtopbar)

    // Baseline Profile Installer
    implementation(libs.androidx.profileinstaller)
}