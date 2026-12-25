# ModMetaGradle

ModMetaGradle is a Gradle plugin for Minecraft mod developers that generates `mods.toml` / `neoforge.mods.toml` directly from your build script.

## Features

- No more manual mods.toml edits.
- Supports Forge and NeoForge.
- Fits right into your Gradle build pipeline: the file is added to `META-INF` by `processResources`.

## Requirements

- JDK 17 or later (up to the newest JDK supported by your Gradle version)
- Gradle 8.8 or later

## Usage

| Platform | Plugin id                                   | Output                        |
|----------|---------------------------------------------|-------------------------------|
| Forge    | `io.github.toapuro.modmetagradle.forge`     | `META-INF/mods.toml`          |
| NeoForge | `io.github.toapuro.modmetagradle.neoforge`  | `META-INF/neoforge.mods.toml` |

Add Maven Central to the plugin repositories in `settings.gradle.kts`:

```kotlin
pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}
```

Then apply the plugin in `build.gradle.kts`. Remove any existing `mods.toml` from `src/main/resources/META-INF`, as it conflicts with the generated one.

```kotlin
import io.github.toapuro.modmetagradle.gradle.enums.LanguageLoader

plugins {
    java
    id("io.github.toapuro.modmetagradle.forge") version "1.0.0"
}

modMeta {
    file {
        modLoader = LanguageLoader.JAVAFML
        loaderVersion = "[47,)"
        license = "MIT"
    }
    mod {
        modId = "examplemod"
        version = "1.0.0"
        displayName = "Example Mod"
    }
    dependencies {
        mod("minecraft") { versionRange = "[1.20.1,1.21)" }
        mod("jei", mandatory = false) { side = "CLIENT" }
    }
}
```

### NeoForge

Dependencies take a `type` instead of `mandatory`. `mixin` and `accessTransformer` can be repeated.

```kotlin
modMeta {
    // file, mod ...
    dependencies {
        mod("jei", type = "optional") { side = "CLIENT" }
    }
    mixin { config = "examplemod.mixins.json" }
    accessTransformer { file = "META-INF/accesstransformer.cfg" }
}
```
