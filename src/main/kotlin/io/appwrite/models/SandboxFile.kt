package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox file
 */
data class SandboxFile(
    /**
     * File or directory name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Entry type. Possible values: file, directory.
     */
    @SerializedName("type")
    val type: String,

    /**
     * File size in bytes.
     */
    @SerializedName("size")
    val size: Long,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "name" to name as Any,
        "type" to type as Any,
        "size" to size as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxFile(
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            type = (if (map.containsKey("type")) map["type"] else "file") as String,
            size = ((if (map.containsKey("size")) map["size"] else 0) as Number).toLong(),
        )
    }
}
