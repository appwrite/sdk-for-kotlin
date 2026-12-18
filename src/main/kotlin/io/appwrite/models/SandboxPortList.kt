package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox ports list
 */
data class SandboxPortList(
    /**
     * Total number of ports that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of ports.
     */
    @SerializedName("ports")
    val ports: List<SandboxPort>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "ports" to ports.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxPortList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            ports = ((if (map.containsKey("ports")) map["ports"] else listOf<Any?>()) as List<Map<String, Any>>).map { SandboxPort.from(map = it) },
        )
    }
}
