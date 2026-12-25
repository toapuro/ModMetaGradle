plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
rootProject.name = "modmetagradle"

include("platform")
include("platform:forge")
include("platform:neoforge")