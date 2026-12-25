package io.github.toapuro.modmetagradle.forge

import io.github.toapuro.modmetagradle.GenerateModMetaTask
import io.github.toapuro.modmetagradle.forge.task.ForgeGenerateModMetaTask
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.named
import org.gradle.language.jvm.tasks.ProcessResources

@Suppress("unused")
class ForgeModMetaPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val ext = ForgeModMetaExtensionImpl.create(target)

        ForgeGenerateModMetaTask.create(target) {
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
