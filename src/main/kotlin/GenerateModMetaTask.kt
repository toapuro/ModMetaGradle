package io.github.toapuro.modmetagradle

import com.electronwill.nightconfig.core.Config
import com.electronwill.nightconfig.core.io.WritingMode
import com.electronwill.nightconfig.toml.TomlWriter
import io.github.toapuro.modmetagradle.ext.newConfig
import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Nested
import org.gradle.api.tasks.TaskAction

abstract class GenerateModMetaTask: DefaultTask() {

    @get:Nested
    lateinit var extensionRef: ModMetaExtension

    @TaskAction
    fun run() {
        val outputFile = extensionRef.outputFile.get().asFile

        outputFile.parentFile.mkdirs()

        val config = newConfig()

        serializeConfig(config, extensionRef)

        TomlWriter().write(config, outputFile, WritingMode.REPLACE)
    }

    abstract fun serializeConfig(config: Config, extension: ModMetaExtension)

    companion object {
        const val NAME = "generateModMeta"
    }
}