plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins.register("modmetagradle-neoforge") {
        id = "io.github.toapuro.modmetagradle.neoforge"
        implementationClass = "io.github.toapuro.modmetagradle.neoforge.NeoForgeModMetaPlugin"
        displayName = "ModMetaGradle"
        description = project.description
    }
}
