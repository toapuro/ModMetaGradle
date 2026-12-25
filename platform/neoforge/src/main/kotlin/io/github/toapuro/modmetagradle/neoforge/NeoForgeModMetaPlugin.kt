package io.github.toapuro.modmetagradle.neoforge

import io.github.toapuro.modmetagradle.GenerateModMetaTask
import io.github.toapuro.modmetagradle.neoforge.task.NeoForgeGenerateModMetaTask
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.named
import org.gradle.language.jvm.tasks.ProcessResources

@Suppress("unused")
class NeoForgeModMetaPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val ext = NeoForgeModMetaExtensionImpl.create(target)
        NeoForgeGenerateModMetaTask.create(target) {
            this.extensionRef = ext
        }

        target.pluginManager.withPlugin("java") {
            target.tasks.named<ProcessResources>("processResources") {
                from(target.tasks.named(GenerateModMetaTask.NAME)) {
                    into("META-INF")
                }
            }
        }
    }
}
