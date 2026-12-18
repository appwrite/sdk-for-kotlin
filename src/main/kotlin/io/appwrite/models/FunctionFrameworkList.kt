package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Function Frameworks List
 */
data class FunctionFrameworkList(
    /**
     * Total number of frameworks that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of frameworks.
     */
    @SerializedName("frameworks")
    val frameworks: List<FunctionFramework>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "frameworks" to frameworks.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = FunctionFrameworkList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            frameworks = ((if (map.containsKey("frameworks")) map["frameworks"] else listOf<Any?>()) as List<Map<String, Any>>).map { FunctionFramework.from(map = it) },
        )
    }
}
