import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.androidx.baselineprofile)
}

val sideBySide = providers.gradleProperty("sideBySide").orNull?.toBoolean() == true
val pushGatewayDid = providers.gradleProperty("PUSH_GATEWAY_DID").orNull
    ?: System.getenv("EXPO_PUBLIC_PUSH_GATEWAY_DID")
    ?: ""
val googleServicesSrc = providers.gradleProperty("CAELUM_GOOGLE_SERVICES_FILE").orNull
    ?: System.getenv("CAELUM_GOOGLE_SERVICES_FILE")
val legalProperties = Properties().apply {
    val legalFile = rootProject.file("legal.properties")
    if (legalFile.isFile) legalFile.inputStream().use(::load)
}
fun legalValue(key: String): String = legalProperties.getProperty(key).orEmpty().trim()
fun buildConfigString(value: String): String = "\"${value.replace("\\", "\\\\").replace("\"", "\\\"")}\""
val hasLegalPublicationConfig = legalValue("publisher.name").isNotBlank() &&
    legalValue("publisher.name") != "Your legal publisher name" &&
    legalValue("publisher.privacy.contact").isNotBlank() &&
    legalValue("publisher.support.contact").isNotBlank() &&
    listOf(
        "publisher.privacy.url",
        "publisher.terms.url",
        "publisher.deletion.url",
        "publisher.support.url",
    ).all { legalValue(it).startsWith("https://") }
val releaseKeystorePath = providers.gradleProperty("CAELUM_RELEASE_KEYSTORE").orNull
    ?: System.getenv("CAELUM_RELEASE_KEYSTORE")
val releaseStorePassword = providers.gradleProperty("CAELUM_RELEASE_STORE_PASSWORD").orNull
    ?: System.getenv("CAELUM_RELEASE_STORE_PASSWORD")
val releaseKeyAlias = providers.gradleProperty("CAELUM_RELEASE_KEY_ALIAS").orNull
    ?: System.getenv("CAELUM_RELEASE_KEY_ALIAS")
val releaseKeyPassword = providers.gradleProperty("CAELUM_RELEASE_KEY_PASSWORD").orNull
    ?: System.getenv("CAELUM_RELEASE_KEY_PASSWORD")
val allowDebugReleaseSigning = providers.gradleProperty("allowDebugReleaseSigning").orNull?.toBoolean() == true
val hasReleaseSigning = !releaseKeystorePath.isNullOrBlank() &&
    file(releaseKeystorePath).isFile &&
    !releaseStorePassword.isNullOrBlank() &&
    !releaseKeyAlias.isNullOrBlank() &&
    !releaseKeyPassword.isNullOrBlank()

val localGoogleServices = file("google-services.json")
if (!googleServicesSrc.isNullOrBlank() && file(googleServicesSrc).exists()) {
    file(googleServicesSrc).copyTo(localGoogleServices, overwrite = true)
}

android {
    namespace = "am.noz.caelum"
    compileSdk = 37

    defaultConfig {
        applicationId = "am.noz.caelum"
        minSdk = 26
        targetSdk = 36
        versionCode = 2
        versionName = "1.138.0-native"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "PUSH_GATEWAY_DID", "\"$pushGatewayDid\"")
        buildConfigField("String", "APP_VERSION_NAME", "\"$versionName\"")
        buildConfigField("String", "COMMIT_SHA", "\"44d0e5cd08\"")
        buildConfigField("String", "LEGAL_PUBLISHER_NAME", buildConfigString(legalValue("publisher.name")))
        buildConfigField("String", "LEGAL_PRIVACY_CONTACT", buildConfigString(legalValue("publisher.privacy.contact")))
        buildConfigField("String", "LEGAL_SUPPORT_CONTACT", buildConfigString(legalValue("publisher.support.contact")))
        buildConfigField("String", "LEGAL_PRIVACY_URL", buildConfigString(legalValue("publisher.privacy.url")))
        buildConfigField("String", "LEGAL_TERMS_URL", buildConfigString(legalValue("publisher.terms.url")))
        buildConfigField("String", "LEGAL_DELETION_URL", buildConfigString(legalValue("publisher.deletion.url")))
        buildConfigField("String", "LEGAL_SUPPORT_URL", buildConfigString(legalValue("publisher.support.url")))

        if (sideBySide) {
            applicationIdSuffix = ".native"
            resValue("string", "app_name", "Caelum Native")
        } else {
            resValue("string", "app_name", "Caelum")
        }
    }

    val localDebugKeystore = file("debug.keystore")
    if (localDebugKeystore.isFile) {
        signingConfigs.getByName("debug") {
            storeFile = localDebugKeystore
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    if (hasReleaseSigning) {
        signingConfigs.create("caelumRelease") {
            storeFile = file(checkNotNull(releaseKeystorePath))
            storePassword = checkNotNull(releaseStorePassword)
            keyAlias = checkNotNull(releaseKeyAlias)
            keyPassword = checkNotNull(releaseKeyPassword)
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            when {
                hasReleaseSigning -> signingConfig = signingConfigs.getByName("caelumRelease")
                allowDebugReleaseSigning -> signingConfig = signingConfigs.getByName("debug")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        create("benchmark") {
            initWith(getByName("release"))
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += listOf("release")
            isDebuggable = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
        resValues = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
        unitTests.isReturnDefaultValues = true
    }
}

tasks.matching { it.name == "assembleRelease" || it.name == "bundleRelease" }.configureEach {
    doFirst {
        if (!allowDebugReleaseSigning) {
            if (!hasReleaseSigning) {
                throw GradleException(
                    "Production release signing is not configured. Set CAELUM_RELEASE_KEYSTORE, " +
                        "CAELUM_RELEASE_STORE_PASSWORD, CAELUM_RELEASE_KEY_ALIAS, and " +
                        "CAELUM_RELEASE_KEY_PASSWORD, or explicitly use -PallowDebugReleaseSigning=true " +
                        "for a local-only artifact.",
                )
            }
            if (!hasLegalPublicationConfig) {
                throw GradleException(
                    "Publisher legal configuration is missing. Copy android-native/legal.properties.example " +
                        "to android-native/legal.properties and fill the publisher identity, contacts, and HTTPS URLs.",
                )
            }
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
    arg("room.incremental", "true")
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.browser)
    implementation(libs.androidx.exifinterface)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.runtime.saveable)

    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.process)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.androidx.glance.appwidget)
    implementation(libs.androidx.glance.material3)

    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)

    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    implementation(libs.coil.gif)
    implementation(libs.coil.svg)

    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.exoplayer.hls)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.datasource.okhttp)

    implementation(libs.okhttp)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.coroutines.android)

    implementation(libs.mlkit.text.recognition)
    implementation(libs.mlkit.genai.image.description)
    implementation(libs.mlkit.barcode.scanning)
    implementation(libs.zxing.core)
    implementation(libs.firebase.messaging)
    implementation(libs.androidx.profileinstaller)

    baselineProfile(project(":baselineprofile"))

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.okhttp.mockwebserver)
    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.test.junit)
    testImplementation(libs.androidx.room.testing)

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.test.junit)
    androidTestImplementation(libs.androidx.test.espresso.core)
}

if (localGoogleServices.exists()) {
    apply(plugin = "com.google.gms.google-services")
}
