package io.github.toapuro.modmetagradle.neoforge

import com.electronwill.nightconfig.core.Config
import io.github.toapuro.modmetagradle.ext.newConfig
import io.github.toapuro.modmetagradle.ext.setValueList
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import io.github.toapuro.modmetagradle.serializer.ObjectSerializer

object NeoForgeMetaInfoSerializer {
    fun serialize(config: Config, extension: NeoForgeModMetaExtension) {
        serializeList(config, "accessTransformers", extension.accessTransformers)
        serializeList(config, "mixins", extension.mixins)
    }

    private fun serializeList(config: Config, name: String, metas: List<MetaInfoCommon.SerializableMeta>) {
        if (metas.isEmpty()) return

        config.setValueList(listOf(name), metas.map { meta ->
            newConfig().also { ObjectSerializer.serialize(meta, it) }
        })
    }
}
