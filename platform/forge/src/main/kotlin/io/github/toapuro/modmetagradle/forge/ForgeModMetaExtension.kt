@file:Suppress("unused")

package io.github.toapuro.modmetagradle.forge

import io.github.toapuro.modmetagradle.ModMetaExtension
import org.gradle.api.Action
import org.gradle.api.tasks.Nested

interface ForgeModMetaExtension: ModMetaExtension {

    @get:Nested override val file: ForgeMetaInfo.ForgeFileMeta
    @get:Nested override val mod: ForgeMetaInfo.ForgeModMeta
    @get:Nested override val dependencies: ForgeDependencies

    fun file(action: Action<in ForgeMetaInfo.ForgeFileMeta>) {
        action.execute(file)
    }

    fun mod(action: Action<in ForgeMetaInfo.ForgeModMeta>) {
        action.execute(mod)
    }

    fun dependencies(action: Action<in ForgeDependencies>) {
        action.execute(dependencies)
    }
}