package io.github.toapuro.modmetagradle.serializer

import com.electronwill.nightconfig.core.Config
import io.github.toapuro.modmetagradle.ext.newConfig
import io.github.toapuro.modmetagradle.ext.nullIfEmpty
import io.github.toapuro.modmetagradle.ext.setValueList
import io.github.toapuro.modmetagradle.gradle.MetaInfoCommon
import io.github.toapuro.modmetagradle.serializer.ObjectSerializer.TRANSFORMS
import io.github.toapuro.modmetagradle.serializer.toml.ConfigName
import io.github.toapuro.modmetagradle.serializer.toml.HideFromConfig
import io.github.toapuro.modmetagradle.serializer.toml.ITransformable
import org.gradle.api.GradleException
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import kotlin.reflect.KClass
import kotlin.reflect.KProperty1
import kotlin.reflect.full.findAnnotations
import kotlin.reflect.full.memberProperties

/**
 * A class that serializes class properties
 *
 * @property TRANSFORMS Transformers that convert values for handling in Config
 */
object ObjectSerializer {
    private val TRANSFORMS = mutableMapOf<KClass<*>, (Any?) -> Any?>()

    fun <T: MetaInfoCommon.SerializableMeta> serialize(data: T, config: Config) =
        serialize(data.topClass(), data, config)

    @Suppress("UNCHECKED_CAST")
    fun <T: Any> serialize(valueKlass: KClass<out T>, data: T, config: Config) {
        valueKlass.memberProperties
            .filter { field -> field.findAnnotations(HideFromConfig::class).isEmpty() }
            .forEach { field ->
                var name = field.name
                field.findAnnotations(ConfigName::class).firstOrNull()?.let {
                    name = it.name
                }
                val isRequired = !field.findAnnotations(Mandatory::class).isEmpty()

                var rawValue: Any? = (field as KProperty1<Any, *>).get(data)

                // Convert
                for (conversion in TRANSFORMS) {
                    if(conversion.key.isInstance(rawValue)) {
                        rawValue = conversion.value.invoke(rawValue)
                    }
                }

                if(rawValue != null) {
                    config.setValueList(listOf(name), rawValue)
                } else if(isRequired) {
                    throw GradleException("Property \"${name}\" is required")
                }
            }
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> registerTransformer(klass: KClass<T>, converter: (T?) -> Any?) {
        TRANSFORMS.put(klass) { converter.invoke(it as T?) }
    }

    init {
        registerTransformer(Property::class) { it?.orNull }
        registerTransformer(ITransformable::class) { it?.transform() }
        registerTransformer(MapProperty::class) { it?.orNull?.nullIfEmpty()}
        registerTransformer(ListProperty::class) { it?.orNull?.nullIfEmpty() }
        registerTransformer(Map::class) {
            it?.let {
                newConfig().apply {
                    it.forEach { (key, value) -> set<Any>(listOf(key.toString()), value) }
                }
            }
        }
    }
}