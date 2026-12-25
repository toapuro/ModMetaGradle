package io.github.toapuro.modmetagradle.neoforge

import io.github.toapuro.modmetagradle.ModMetaExtension
import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.api.file.ProjectLayout
import org.gradle.api.model.ObjectFactory
import org.gradle.kotlin.dsl.newInstance
import javax.inject.Inject

abstract class NeoForgeModMetaExtensionImpl @Inject constructor(
    private val layout: ProjectLayout,
    private val objects: ObjectFactory
) : NeoForgeModMetaExtension {

    override val accessTransformers = mutableListOf<NeoForgeMetaInfo.NeoForgeAccessTransformerMeta>()
    override val mixins = mutableListOf<NeoForgeMetaInfo.NeoForgeMixinMeta>()

    override fun accessTransformer(action: Action<in NeoForgeMetaInfo.NeoForgeAccessTransformerMeta>) {
        accessTransformers.add(objects.newInstance<NeoForgeMetaInfo.NeoForgeAccessTransformerMeta>().also(action::execute))
    }

    override fun mixin(action: Action<in NeoForgeMetaInfo.NeoForgeMixinMeta>) {
        mixins.add(objects.newInstance<NeoForgeMetaInfo.NeoForgeMixinMeta>().also(action::execute))
    }

    override fun autoBuildOutput() {
        outputFile.set(layout.buildDirectory.file("generated/modMeta/neoforge.mods.toml"))
    }

    companion object {
        fun create(project: Project): NeoForgeModMetaExtension {
            return project.extensions.create(
                NeoForgeModMetaExtension::class.java,
                ModMetaExtension.NAME,
                NeoForgeModMetaExtensionImpl::class.java
            ).also { it.autoBuildOutput() }
        }
    }
}
