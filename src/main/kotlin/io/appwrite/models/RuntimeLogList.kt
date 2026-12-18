package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Runtime log list
 */
data class RuntimeLogList(
    /**
     * Total number of logs that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of logs.
     */
    @SerializedName("logs")
    val logs: List<RuntimeLog>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "logs" to logs.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = RuntimeLogList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            logs = ((if (map.containsKey("logs")) map["logs"] else listOf<Any?>()) as List<Map<String, Any>>).map { RuntimeLog.from(map = it) },
        )
    }
}
