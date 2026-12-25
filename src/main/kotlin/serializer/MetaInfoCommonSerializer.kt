package io.github.toapuro.modmetagradle.serializer

import com.electronwill.nightconfig.core.Config
import io.github.toapuro.modmetagradle.ext.createSingleList
import io.github.toapuro.modmetagradle.ext.newConfig
import io.github.toapuro.modmetagradle.ext.setValueList
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon

object MetaInfoCommonSerializer {

    fun serialize(config: Config, fileMeta: MetaInfoCommon.FileMeta, modMeta: MetaInfoCommon.ModMeta, dependencies: List<MetaInfoCommon.DependencyMeta>) {
        ObjectSerializer.serialize(fileMeta, config)

        // [[mods]]
        val modConfig = config.createSingleList(listOf("mods"))

        ObjectSerializer.serialize(modMeta, modConfig)

        val dependencyList = mutableListOf<Config>()
        for (dependencyMeta in dependencies) {
            val dependencyConfig = newConfig()
            ObjectSerializer.serialize(dependencyMeta, dependencyConfig)

            dependencyList.add(dependencyConfig)
        }

        // [[dependencies.${modId}]]
        if (dependencyList.isNotEmpty()) {
            config.setValueList(listOf("dependencies", modMeta.modId.get()), dependencyList)
        }
    }
}