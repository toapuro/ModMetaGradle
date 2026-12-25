import com.vanniktech.maven.publish.MavenPublishBaseExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

val artifactName = project.property("artifactName")
val commonMain = rootProject.extensions.getByType<SourceSetContainer>()["main"]
val commonOutput = commonMain.output

// Local publishing works without a signing key
val signingRequired = listOf("signingInMemoryKey", "signing.keyId").any { providers.gradleProperty(it).isPresent } ||
    gradle.startParameter.taskNames.any { "MavenCentral" in it }

subprojects {
    val moduleName = "$artifactName-$name"

    group = rootProject.group
    version = rootProject.version
    description = rootProject.description

    apply(plugin = "org.gradle.kotlin.kotlin-dsl")
    apply(plugin = "com.vanniktech.maven.publish")

    repositories {
        mavenCentral()
        gradlePluginPortal()
    }

    dependencies {
        "compileOnly"(commonOutput)
        "implementation"("com.electronwill.night-config:toml:3.6.0")

        "testImplementation"(commonOutput)
        "testImplementation"(kotlin("test"))
        "testImplementation"(gradleTestKit())
    }

    configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    configure<KotlinJvmProjectExtension> {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
            freeCompilerArgs.add("-Xjdk-release=17")
        }
    }

    tasks.withType<Jar>().configureEach {
        archiveBaseName.set(moduleName)
    }

    tasks.named<Jar>("jar") {
        from(commonOutput)
    }

    tasks.withType<Jar>().matching { it.name == "sourcesJar" }.configureEach {
        from(commonMain.allSource)
    }

    tasks.withType<PluginUnderTestMetadata>().configureEach {
        pluginClasspath.from(commonOutput)
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }

    configure<MavenPublishBaseExtension> {
        publishToMavenCentral()
        if (signingRequired) signAllPublications()

        coordinates(group.toString(), moduleName, version.toString())

        pom {
            name = moduleName
            description = project.description
            inceptionYear = "2026"
            url = "https://github.com/toapuro/ModMetaGradle"
            licenses {
                license {
                    name = "MIT License"
                    url = "https://opensource.org/license/mit"
                }
            }
            developers {
                developer {
                    id = "toapuro"
                    name = "toapuro"
                    url = "https://github.com/toapuro"
                }
            }
            scm {
                url = "https://github.com/toapuro/ModMetaGradle"
                connection = "scm:git:https://github.com/toapuro/ModMetaGradle.git"
                developerConnection = "scm:git:ssh://git@github.com/toapuro/ModMetaGradle.git"
            }
        }
    }
}
