package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox processes list
 */
data class SandboxProcessList(
    /**
     * Total number of processes that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of processes.
     */
    @SerializedName("processes")
    val processes: List<SandboxProcess>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "processes" to processes.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxProcessList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            processes = ((if (map.containsKey("processes")) map["processes"] else listOf<Any?>()) as List<Map<String, Any>>).map { SandboxProcess.from(map = it) },
        )
    }
}
