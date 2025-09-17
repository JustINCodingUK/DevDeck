import org.gradle.accessors.dm.LibrariesForLibs
import org.gradle.accessors.dm.RootProjectAccessor
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.compose.ComposePlugin.Dependencies

val lib = the<LibrariesForLibs>()
val projectAccessor = the<RootProjectAccessor>()

subprojects {

    apply(lib.plugins.kotlinMultiplatform)
    apply(lib.plugins.composeCompiler)
    apply(lib.plugins.composeMultiplatform)
    apply(lib.plugins.composeHotReload)
    apply(lib.plugins.ksp)

    repositories {
        mavenCentral()
        mavenLocal()
        google()
    }

    extensions.configure<KotlinMultiplatformExtension> {
        jvm("desktop")

        sourceSets {
            commonMain {
                dependencies {
                    val compose = Dependencies(project)

                    implementation(lib.koin.compose)
                    implementation(lib.koin.compose.viewmodel)
                    implementation(lib.koin.compose.nav)
                    implementation(lib.koin.core)

                    implementation(projectAccessor.core.ui)
                    implementation(projectAccessor.core.di)
                    implementation(projectAccessor.core.model)
                    implementation(projectAccessor.core.data)
                    implementation(projectAccessor.core.util)

                    implementation(lib.kotlin.stdlib)
                    implementation(compose.runtime)
                    implementation(compose.foundation)
                    implementation(compose.material3)
                    implementation(compose.ui)
                    implementation(compose.components.resources)
                    implementation(compose.components.uiToolingPreview)
                    implementation(lib.androidx.lifecycle.runtimeCompose)
                    implementation(compose.desktop.currentOs)
                }
            }

            val desktopMain by getting {
                resources.srcDir("build/generated/ksp/desktop/desktopMain/resources")
            }

            commonTest {
                dependencies {
                    implementation(lib.kotlin.test)
                }
            }
        }
    }

    dependencies {
        add("kspDesktop", projectAccessor.core.di)
    }
}

fun Project.apply(pluginSpec: Provider<PluginDependency>) {
    apply(plugin = pluginSpec.get().pluginId)
}