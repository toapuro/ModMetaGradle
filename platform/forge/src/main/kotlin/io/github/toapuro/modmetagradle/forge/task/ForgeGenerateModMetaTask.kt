package io.github.toapuro.modmetagradle.forge.task

import com.electronwill.nightconfig.core.Config
import io.github.toapuro.modmetagradle.GenerateModMetaTask
import io.github.toapuro.modmetagradle.ModMetaExtension
import io.github.toapuro.modmetagradle.serializer.MetaInfoCommonSerializer
import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.work.DisableCachingByDefault

@DisableCachingByDefault(because = "Not worth caching")
abstract class ForgeGenerateModMetaTask : GenerateModMetaTask() {
    override fun serializeConfig(
        config: Config,
        extension: ModMetaExtension
    ) {
        MetaInfoCommonSerializer.serialize(config, extension.file, extension.mod, extension.dependencies.getAllDependencies())
    }

    companion object {
        fun create(project: Project, action: Action<ForgeGenerateModMetaTask>) {
            project.tasks.register(NAME, ForgeGenerateModMetaTask::class.java) {
                action.execute(this)
            }
        }
    }
}