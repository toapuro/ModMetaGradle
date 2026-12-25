@file:Suppress("unused")

package io.github.toapuro.modmetagradle.gradle.enums

import io.github.toapuro.modmetagradle.serializer.toml.ITransformable

enum class LanguageLoader : ITransformable {
    JAVAFML,
    LOWCODEFML;

    override fun transform(): Any = toString()

    override fun toString(): String {
        return name.lowercase()
    }
}