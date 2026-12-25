@file:Suppress("unused")

package io.github.toapuro.modmetagradle.forge

import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import io.github.toapuro.modmetagradle.serializer.Mandatory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import kotlin.reflect.KClass

object ForgeMetaInfo {
    abstract class ForgeFileMeta : MetaInfoCommon.FileMeta() {

        /** Default false */
        @get:Input @get:Optional abstract val clientSideOnly: Property<Boolean>

        override fun topClass(): KClass<*> = ForgeFileMeta::class
    }

    abstract class ForgeModMeta: MetaInfoCommon.ModMeta() {

        /** Default "MATCH_VERSION" */
        @get:Input @get:Optional abstract val displayTest: Property<String>

        override fun topClass(): KClass<*> = ForgeModMeta::class
    }

    abstract class ForgeDependencyMeta: MetaInfoCommon.DependencyMeta() {

        @get:Input @Mandatory abstract val mandatory: Property<Boolean>

        override fun topClass(): KClass<*> = ForgeDependencyMeta::class
    }
}