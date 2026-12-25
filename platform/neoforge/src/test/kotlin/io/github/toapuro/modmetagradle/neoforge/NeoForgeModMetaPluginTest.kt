package io.github.toapuro.modmetagradle.neoforge

import com.electronwill.nightconfig.core.Config
import com.electronwill.nightconfig.toml.TomlParser
import org.gradle.testkit.runner.GradleRunner
import org.gradle.testkit.runner.TaskOutcome
import org.junit.jupiter.api.io.TempDir
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NeoForgeModMetaPluginTest {
    @TempDir
    lateinit var projectDir: File

    private fun runner(vararg args: String) = GradleRunner.create()
        .withProjectDir(projectDir)
        .withPluginClasspath()
        .withArguments(*args, "--stacktrace")

    private fun setup(script: String, name: String = "build.gradle.kts") {
        projectDir.resolve("settings.gradle.kts").writeText("rootProject.name = \"example\"")
        projectDir.resolve(name).writeText(script)
        projectDir.resolve("src/main/resources").mkdirs()
        projectDir.resolve("src/main/resources/other.txt").writeText("other")
    }

    private fun parseOutput(): Config =
        TomlParser().parse(projectDir.resolve("build/resources/main/META-INF/neoforge.mods.toml").readText())

    @Test
    fun generatesFullMetadata() {
        setup("""
            import io.github.toapuro.modmetagradle.gradle.enums.LanguageLoader

            plugins {
                java
                id("io.github.toapuro.modmetagradle.neoforge")
            }

            modMeta {
                file {
                    modLoader = LanguageLoader.JAVAFML
                    loaderVersion = "[47,)"
                    license = "MIT"
                }
                mod {
                    modId = "examplemod"
                    version = "1.2.3"
                    modProperties.put("some.key", "value")
                }
                dependencies {
                    mod("minecraft") { versionRange = "[1.20.1,)" }
                    mod("other", type = "optional") {}
                }
                accessTransformer { file = "at.cfg" }
                mixin { config = "a.mixins.json" }
                mixin { config = "b.mixins.json" }
            }
        """.trimIndent())

        val result = runner("processResources").build()
        assertEquals(TaskOutcome.SUCCESS, result.task(":generateModMeta")?.outcome)

        val config = parseOutput()
        assertEquals("javafml", config.get("modLoader"))
        assertEquals("[47,)", config.get("loaderVersion"))
        assertFalse(config.contains("topClass"))

        val mod = config.get<List<Config>>("mods").single()
        assertEquals("examplemod", mod.get("modId"))
        assertEquals("1.2.3", mod.get("version"))
        assertEquals("value", mod.get(listOf("modproperties", "some.key")))

        val dependencies = config.get<List<Config>>("dependencies.examplemod")
        assertEquals(listOf("minecraft", "other"), dependencies.map { it.get<String>("modId") })
        assertEquals("[1.20.1,)", dependencies[0].get("versionRange"))
        assertEquals(listOf("required", "optional"), dependencies.map { it.get<String>("type") })
        assertEquals("at.cfg", config.get<List<Config>>("accessTransformers").single().get("file"))
        assertEquals(
            listOf("a.mixins.json", "b.mixins.json"),
            config.get<List<Config>>("mixins").map { it.get<String>("config") }
        )

        val rerun = runner("processResources").build()
        assertEquals(TaskOutcome.UP_TO_DATE, rerun.task(":generateModMeta")?.outcome)
        assertEquals(TaskOutcome.UP_TO_DATE, rerun.task(":processResources")?.outcome)
    }

    @Test
    fun worksWithMinimalGroovyScript() {
        setup("""
            import io.github.toapuro.modmetagradle.gradle.enums.LanguageLoader

            plugins {
                id 'io.github.toapuro.modmetagradle.neoforge'
                id 'java'
            }

            modMeta {
                file {
                    modLoader = LanguageLoader.LOWCODEFML
                    loaderVersion = '[1,)'
                    license = 'MIT'
                }
                mod { modId = 'examplemod' }
            }
        """.trimIndent(), "build.gradle")

        runner("processResources").build()

        val config = parseOutput()
        assertEquals("lowcodefml", config.get("modLoader"))
        assertFalse(config.contains("dependencies"))
        assertFalse(config.contains("mixins"))
    }

    @Test
    fun failsWhenMandatoryPropertyIsMissing() {
        setup("""
            plugins {
                java
                id("io.github.toapuro.modmetagradle.neoforge")
            }
        """.trimIndent())

        val result = runner("generateModMeta").buildAndFail()
        assertTrue("modId" in result.output)
    }
}
