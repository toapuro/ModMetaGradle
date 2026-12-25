package io.github.toapuro.modmetagradle.forge

import io.github.toapuro.modmetagradle.ModMetaExtension
import org.gradle.api.Project
import org.gradle.api.file.ProjectLayout
import javax.inject.Inject

abstract class ForgeModMetaExtensionImpl @Inject constructor(
    private val layout: ProjectLayout
) : ForgeModMetaExtension {

    override fun autoBuildOutput() {
        outputFile.set(layout.buildDirectory.file("generated/modMeta/mods.toml"))
    }

    companion object {
        fun create(project: Project): ForgeModMetaExtension {
            return project.extensions.create(
                ForgeModMetaExtension::class.java,
                ModMetaExtension.NAME,
                ForgeModMetaExtensionImpl::class.java
            ).also { it.autoBuildOutput() }
        }
    }
}
