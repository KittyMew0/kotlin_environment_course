package dsl

class JsonObjectBuilder {
    private val properties = mutableMapOf<String, Any?>()

    fun add(key: String, value: Any?) {
        properties[key] = value
    }

    fun build(): Map<String, Any?> = properties.toMap()
}

class JsonArrayBuilder {
    private val items = mutableListOf<Any?>()

    fun add(value: Any?) {
        items.add(value)
    }

    fun build(): List<Any?> = items.toList()
}

fun jsonObject(init: JsonObjectBuilder.() -> Unit): Map<String, Any?> {
    val builder = JsonObjectBuilder()
    builder.init()
    return builder.build()
}

fun jsonArray(init: JsonArrayBuilder.() -> Unit): List<Any?> {
    val builder = JsonArrayBuilder()
    builder.init()
    return builder.build()
}

fun Any?.toJsonString(): String {
    return when (this) {
        null -> "null"
        is String -> "\"${escapeJsonString(this)}\""
        is Number -> toString()
        is Boolean -> toString()
        is Map<*, *> -> {
            val entries = this.entries.joinToString(",") { (key, value) ->
                "\"${escapeJsonString(key.toString())}\":${value.toJsonString()}"
            }
            "{$entries}"
        }
        is List<*> -> {
            val items = this.joinToString(",") { it.toJsonString() }
            "[$items]"
        }
        else -> "\"${escapeJsonString(toString())}\""
    }
}

private fun escapeJsonString(str: String): String {
    return str
        .replace("\\", "\\\\")
        .replace("\"", "\\\"")
        .replace("\n", "\\n")
        .replace("\r", "\\r")
        .replace("\t", "\\t")
}