@file:Suppress("unused")

package io.github.toapuro.modmetagradle.neoforge

import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import io.github.toapuro.modmetagradle.serializer.Mandatory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import kotlin.reflect.KClass

object NeoForgeMetaInfo {

    abstract class NeoForgeFileMeta: MetaInfoCommon.FileMeta() {
        override fun topClass(): KClass<*> = NeoForgeFileMeta::class
    }

    abstract class NeoForgeModMeta: MetaInfoCommon.ModMeta() {

        /**
         * Default nothing
         *
         * Example: META-INF/enumextensions.json
         */
        @get:Input @get:Optional abstract val enumExtensions: Property<String>

        /**
         * Default nothing
         *
         * Example: META-INF/feature_flags.json
         */
        @get:Input @get:Optional abstract val featureFlags: Property<String>

        override fun topClass(): KClass<*> = NeoForgeModMeta::class
    }

    /**
     * @see <a href="https://docs.neoforged.net/docs/gettingstarted/modfiles/#access-transformer-specific-properties">#access-transformer-specific-properties</a>
     */
    abstract class NeoForgeAccessTransformerMeta: MetaInfoCommon.SerializableMeta {

        /** Example: "at.cfg" */
        @get:Input @Mandatory abstract val file: Property<String>

        override fun topClass(): KClass<*> = NeoForgeAccessTransformerMeta::class
    }

    /**
     * @see <a href="https://docs.neoforged.net/docs/gettingstarted/modfiles/#mixin-configuration-properties">#mixin-configuration-properties</a>
     */
    abstract class NeoForgeMixinMeta: MetaInfoCommon.SerializableMeta {

        /** Example: "examplemod.mixins.json" */
        @get:Input @Mandatory abstract val config: Property<String>

        override fun topClass(): KClass<*> = NeoForgeMixinMeta::class
    }

    abstract class NeoForgeDependencyMeta: MetaInfoCommon.DependencyMeta() {
        /** Default "required" */
        @get:Input @get:Optional abstract val type: Property<String>

        /** Default nothing */
        @get:Input @get:Optional abstract val reason: Property<String>

        override fun topClass(): KClass<*> = NeoForgeDependencyMeta::class
    }
}