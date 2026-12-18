package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandboxes list
 */
data class SandboxList(
    /**
     * Total number of sandboxes that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of sandboxes.
     */
    @SerializedName("sandboxes")
    val sandboxes: List<Sandbox>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "sandboxes" to sandboxes.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            sandboxes = ((if (map.containsKey("sandboxes")) map["sandboxes"] else listOf<Any?>()) as List<Map<String, Any>>).map { Sandbox.from(map = it) },
        )
    }
}
