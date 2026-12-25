package io.github.toapuro.modmetagradle.ext

import com.electronwill.nightconfig.core.Config
import com.electronwill.nightconfig.toml.TomlFormat


fun Config.setValue(path: String, value: Any): Unit = set<Unit>(path, value)

fun Config.setValueList(path: List<String>, value: Any): Unit = set<Unit>(path, value)

fun newConfig(): Config = Config.of({ LinkedHashMap<String, Any>() }, TomlFormat.instance())

fun Config.createSingleList(path: List<String>): Config {
    val config = newConfig()
    setValueList(path, listOf(config))
    return config
}