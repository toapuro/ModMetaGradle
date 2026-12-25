package io.github.toapuro.modmetagradle.gradle

import org.gradle.api.tasks.Nested

interface IDependenciesProvider {
    @Nested
    fun getAllDependencies(): List<MetaInfoCommon.DependencyMeta>
}