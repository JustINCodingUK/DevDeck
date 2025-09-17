plugins {
    alias(libs.plugins.buildconfig)
}

repositories {
    mavenCentral()
    mavenLocal()
    google()
}

val deckReferencesDirectory = "\"${System.getProperty("user.home")}/.devdeck/install_refs/\""
buildConfig {
    buildConfigField("String", "DECK_REFERENCE_DIR", deckReferencesDirectory)
}

kotlin {
    jvm("desktop")
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.core.deckApi)
                implementation(projects.core.probe)
            }
        }
    }
}

