import org.gradle.accessors.dm.LibrariesForLibs
import org.gradle.accessors.dm.RootProjectAccessor
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

val lib = the<LibrariesForLibs>()
val projectAccessors = the<RootProjectAccessor>()

subprojects {

    apply(lib.plugins.ksp)
    apply(lib.plugins.kotlinMultiplatform)

    extensions.configure<KotlinMultiplatformExtension> {
        jvm("desktop")

        sourceSets {
            val desktopMain by getting {
                dependencies {
                    implementation(lib.kotlin.stdlib)
                    implementation(lib.koin.core)
                    implementation(lib.kotlinx.coroutines.core)
                    implementation(projectAccessors.core.di)
                }

                resources.srcDir("build/generated/ksp/desktop/desktopMain/resources")
            }
        }
    }

    dependencies {
        add("kspDesktop", projectAccessors.core.di)
    }
}

fun Project.apply(pluginSpec: Provider<PluginDependency>) {
    apply(plugin = pluginSpec.get().pluginId)
}