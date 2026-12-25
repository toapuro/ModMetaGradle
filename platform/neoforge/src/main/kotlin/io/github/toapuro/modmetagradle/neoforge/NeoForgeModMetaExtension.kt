@file:Suppress("unused")

package io.github.toapuro.modmetagradle.neoforge

import io.github.toapuro.modmetagradle.ModMetaExtension
import org.gradle.api.Action
import org.gradle.api.tasks.Nested

interface NeoForgeModMetaExtension: ModMetaExtension {

    @get:Nested override val file: NeoForgeMetaInfo.NeoForgeFileMeta
    @get:Nested override val mod: NeoForgeMetaInfo.NeoForgeModMeta
    @get:Nested override val dependencies: NeoForgeDependencies

    @get:Nested val accessTransformers: List<NeoForgeMetaInfo.NeoForgeAccessTransformerMeta>
    @get:Nested val mixins: List<NeoForgeMetaInfo.NeoForgeMixinMeta>

    fun file(action: Action<in NeoForgeMetaInfo.NeoForgeFileMeta>) {
        action.execute(file)
    }

    fun mod(action: Action<in NeoForgeMetaInfo.NeoForgeModMeta>) {
        action.execute(mod)
    }

    fun dependencies(action: Action<in NeoForgeDependencies>) {
        action.execute(dependencies)
    }

    /** Adds an [[accessTransformers]] entry */
    fun accessTransformer(action: Action<in NeoForgeMetaInfo.NeoForgeAccessTransformerMeta>)

    /** Adds a [[mixins]] entry */
    fun mixin(action: Action<in NeoForgeMetaInfo.NeoForgeMixinMeta>)
}
