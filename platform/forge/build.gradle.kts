plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins.register("modmetagradle-forge") {
        id = "io.github.toapuro.modmetagradle.forge"
        implementationClass = "io.github.toapuro.modmetagradle.forge.ForgeModMetaPlugin"
        displayName = "ModMetaGradle"
        description = project.description
    }
}
