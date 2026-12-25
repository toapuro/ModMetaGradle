@file:Suppress("unused")

package io.github.toapuro.modmetagradle.forge

import io.github.toapuro.modmetagradle.gradle.IDependenciesProvider
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.kotlin.dsl.newInstance
import javax.inject.Inject

abstract class ForgeDependencies @Inject constructor(private val objects: ObjectFactory): IDependenciesProvider {

    private val list = mutableListOf<MetaInfoCommon.DependencyMeta>()

    @JvmOverloads
    fun mod(modId: String, mandatory: Boolean = true, configure: Action<ForgeMetaInfo.ForgeDependencyMeta>) {
        val dependency = objects.newInstance(ForgeMetaInfo.ForgeDependencyMeta::class)
        dependency.id.set(modId)
        dependency.mandatory.set(mandatory)

        configure.execute(dependency)
        list.add(dependency)
    }

    override fun getAllDependencies(): List<MetaInfoCommon.DependencyMeta> {
        return list
    }
}