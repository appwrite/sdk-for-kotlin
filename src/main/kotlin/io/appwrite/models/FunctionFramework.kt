package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Function Framework
 */
data class FunctionFramework(
    /**
     * Framework key.
     */
    @SerializedName("key")
    val key: String,

    /**
     * Framework name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Runtimes the framework can run on.
     */
    @SerializedName("runtimes")
    val runtimes: List<String>,

    /**
     * Default entrypoint: the file that starts the app.
     */
    @SerializedName("entrypoint")
    val entrypoint: String,

    /**
     * Default build command.
     */
    @SerializedName("installCommand")
    val installCommand: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "key" to key as Any,
        "name" to name as Any,
        "runtimes" to runtimes as Any,
        "entrypoint" to entrypoint as Any,
        "installCommand" to installCommand as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = FunctionFramework(
            key = (if (map.containsKey("key")) map["key"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            runtimes = (if (map.containsKey("runtimes")) map["runtimes"] else listOf<Any?>()) as List<String>,
            entrypoint = (if (map.containsKey("entrypoint")) map["entrypoint"] else "") as String,
            installCommand = (if (map.containsKey("installCommand")) map["installCommand"] else "") as String,
        )
    }
}
