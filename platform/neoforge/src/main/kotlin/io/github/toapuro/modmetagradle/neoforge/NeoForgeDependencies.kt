@file:Suppress("unused")

package io.github.toapuro.modmetagradle.neoforge

import io.github.toapuro.modmetagradle.gradle.IDependenciesProvider
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.kotlin.dsl.newInstance
import javax.inject.Inject

abstract class NeoForgeDependencies @Inject constructor(private val objects: ObjectFactory): IDependenciesProvider {

    private val list = mutableListOf<MetaInfoCommon.DependencyMeta>()

    @JvmOverloads
    fun mod(modId: String, type: String = "required", configure: Action<NeoForgeMetaInfo.NeoForgeDependencyMeta>) {
        val dependency = objects.newInstance(NeoForgeMetaInfo.NeoForgeDependencyMeta::class)
        dependency.id.set(modId)
        dependency.type.set(type)

        configure.execute(dependency)
        list.add(dependency)
    }

    override fun getAllDependencies(): List<MetaInfoCommon.DependencyMeta> {
        return list
    }
}