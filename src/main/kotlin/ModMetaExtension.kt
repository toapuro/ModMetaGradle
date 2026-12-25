package io.github.toapuro.modmetagradle

import io.github.toapuro.modmetagradle.gradle.IDependenciesProvider
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.Nested
import org.gradle.api.tasks.OutputFile

interface ModMetaExtension {
    /** Default build/generated/modMeta/(neoforge.)mods.toml, copied into META-INF by processResources */
    @get:OutputFile
    val outputFile: RegularFileProperty

    @get:Nested
    val file: MetaInfoCommon.FileMeta

    @get:Nested
    val mod: MetaInfoCommon.ModMeta

    @get:Nested
    val dependencies: IDependenciesProvider

    /** Resets [outputFile] to the default location */
    fun autoBuildOutput()

    companion object {
        const val NAME: String = "modMeta"
    }
}