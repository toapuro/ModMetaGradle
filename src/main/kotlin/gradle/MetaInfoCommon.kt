@file:Suppress("unused")

package io.github.toapuro.modmetagradle.gradle

import io.github.toapuro.modmetagradle.gradle.enums.LanguageLoader
import io.github.toapuro.modmetagradle.serializer.Mandatory
import io.github.toapuro.modmetagradle.serializer.toml.ConfigName
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import kotlin.reflect.KClass

/**
 * Represents the mods.toml format
 * @see <a href="https://docs.minecraftforge.net/en/latest/gettingstarted/modfiles/">Forge</a>
 * @see <a href="https://docs.neoforged.net/docs/gettingstarted/modfiles/#neoforgemodstoml">Neoforge</a>
 */
object MetaInfoCommon {
    interface SerializableMeta {
        // Since annotations are removed from the properties of the implementation class,
        // the definition class must be explicitly specified.
        fun topClass(): KClass<*>
    }

    /**
     * @see <a href="https://docs.minecraftforge.net/en/latest/gettingstarted/modfiles/#non-mod-specific-properties">#non-mod-specific-properties</a>
     */
    abstract class FileMeta: SerializableMeta {

        /** Example: LanguageLoader.JAVAFML */
        @get:Input @Mandatory abstract val modLoader: Property<LanguageLoader>

        /**
         * Language loader version range
         *
         * @see <a href="https://maven.apache.org/enforcer/enforcer-rules/versionRanges.html">Version Range Format</a>
         */
        @get:Input @Mandatory abstract val loaderVersion: Property<String>

        /** Example: "MIT"*/
        @get:Input @Mandatory abstract val license: Property<String>

        /** Default false */
        @get:Input @get:Optional abstract val showAsResourcePack: Property<Boolean>

        /** Default [] */
        @get:Input @get:Optional abstract val services: ListProperty<String>

        /** Default {} */
        @get:Input @get:Optional abstract val properties: MapProperty<String, String>

        /** Default nothing */
        @get:Input @get:Optional abstract val issueTrackerURL: Property<String>
    }

    /**
     * @see <a href="https://docs.minecraftforge.net/en/latest/gettingstarted/modfiles/#mod-specific-properties">#mod-specific-properties</a>
     */
    abstract class ModMeta: SerializableMeta {

        @get:Input @Mandatory abstract val modId: Property<String>

        /** Default value of modId */
        @get:Input @get:Optional abstract val namespace: Property<String>

        /** Default 1.0 */
        @get:Input @get:Optional abstract val version: Property<String>

        /** Default value of modId */
        @get:Input @get:Optional abstract val displayName: Property<String>

        /** Default "MISSING DESCRIPTION" */
        @get:Input @get:Optional abstract val description: Property<String>

        /** Default nothing, */
        @get:Input @get:Optional abstract val logoFile: Property<String>

        /** Default true */
        @get:Input @get:Optional abstract val logoBlur: Property<Boolean>

        /** Default nothing */
        @get:Input @get:Optional abstract val updateJSONURL: Property<String>

        /** Default {} */
        @get:Input @get:Optional abstract val features: MapProperty<String, String>

        /** Default value {} */
        @ConfigName("modproperties")
        @get:Input @get:Optional abstract val modProperties: MapProperty<String, String>

        /** Default nothing */
        @get:Input @get:Optional abstract val modUrl: Property<String>

        /** Default nothing */
        @get:Input @get:Optional abstract val credits: Property<String>

        /** Default nothing */
        @get:Input @get:Optional abstract val authors: Property<String>

        /** Default nothing */
        @get:Input @get:Optional abstract val displayURL: Property<String>

        override fun topClass(): KClass<*> = ModMeta::class
    }

    /**
     * @see <a href="https://docs.minecraftforge.net/en/latest/gettingstarted/modfiles/#dependency-configurations">#dependency-configurations</a>
     */
    abstract class DependencyMeta: SerializableMeta {

        @ConfigName("modId")
        @get:Input @Mandatory abstract val id: Property<String>

        /**
         * Default ""
         *
         * Mod version range
         *
         * @see <a href="https://maven.apache.org/enforcer/enforcer-rules/versionRanges.html">Version Range Format</a>
         */
        @get:Input @get:Optional abstract val versionRange: Property<String>

        /** Default "NONE" */
        @get:Input @get:Optional abstract val ordering: Property<String>

        /** Default "BOTH" */
        @get:Input @get:Optional abstract val side: Property<String>

        /** Default nothing */
        @get:Input @get:Optional abstract val referralUrl: Property<String>
    }
}