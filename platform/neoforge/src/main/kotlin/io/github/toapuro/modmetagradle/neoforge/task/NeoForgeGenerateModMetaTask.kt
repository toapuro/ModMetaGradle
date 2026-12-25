package io.github.toapuro.modmetagradle.neoforge.task

import com.electronwill.nightconfig.core.Config
import io.github.toapuro.modmetagradle.GenerateModMetaTask
import io.github.toapuro.modmetagradle.ModMetaExtension
import io.github.toapuro.modmetagradle.neoforge.NeoForgeMetaInfoSerializer
import io.github.toapuro.modmetagradle.neoforge.NeoForgeModMetaExtension
import io.github.toapuro.modmetagradle.serializer.MetaInfoCommonSerializer
import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.work.DisableCachingByDefault

@DisableCachingByDefault(because = "Not worth caching")
abstract class NeoForgeGenerateModMetaTask : GenerateModMetaTask() {

    override fun serializeConfig(
        config: Config,
        extension: ModMetaExtension
    ) {
        MetaInfoCommonSerializer.serialize(config, extension.file, extension.mod, extension.dependencies.getAllDependencies())

        if(extension is NeoForgeModMetaExtension) {
            NeoForgeMetaInfoSerializer.serialize(config, extension)
        }
    }

    companion object {
        fun create(project: Project, action: Action<NeoForgeGenerateModMetaTask>) {
            project.tasks.register(NAME, NeoForgeGenerateModMetaTask::class.java) {
                action.execute(this)
            }
        }
    }
}