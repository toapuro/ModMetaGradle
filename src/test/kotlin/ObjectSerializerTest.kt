
import com.electronwill.nightconfig.core.Config
import com.electronwill.nightconfig.toml.TomlParser
import com.electronwill.nightconfig.toml.TomlWriter
import io.github.toapuro.modmetagradle.serializer.ObjectSerializer
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.testfixtures.ProjectBuilder
import kotlin.test.Test
import kotlin.test.assertEquals

inline fun <reified T : Any> ObjectFactory.constProperty(value: T?): Property<T> =
    property(T::class.java).apply { set(value) }
inline fun <reified T : Any> ObjectFactory.constListProperty(value: List<T>): ListProperty<T> =
    listProperty(T::class.java).apply { set(value) }
inline fun <reified K : Any, reified V : Any> ObjectFactory.constMapProperty(map: Map<K, V>): MapProperty<K, V> =
    mapProperty(K::class.java, V::class.java).apply { putAll(map) }


class ObjectSerializerTest {

    @Test
    fun serializeTest() {
        val project = ProjectBuilder.builder().build()
        val objects = project.objects

        val data = TestData(
            "HelloWorld",
            objects.constProperty("1.0"),
            objects.constListProperty(listOf("element1", "element2")),
            objects.constMapProperty(mapOf("ping" to "pong"))
        )

        val config = Config.inMemory()
        ObjectSerializer.serialize<TestData>(TestData::class, data, config)

        val parsed = TomlParser().parse(TomlWriter().writeToString(config))
        assertEquals("HelloWorld", parsed.get("name"))
        assertEquals("1.0", parsed.get("version"))
        assertEquals(listOf("element1", "element2"), parsed.get("hoge"))
        assertEquals("pong", parsed.get("huga.ping"))
    }

    data class TestData(
        val name: String,
        val version: Property<String>,
        val hoge: ListProperty<String>,
        val huga: MapProperty<String, String>
    )
}