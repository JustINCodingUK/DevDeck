plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {

    jvm("desktop")

    sourceSets {
        val desktopMain by getting {
            dependencies {
                implementation(libs.koin.core)
                implementation(projects.core.probe)
                implementation(projects.core.datastore)
            }
        }
    }
}