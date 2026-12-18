package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Analytics goals list
 */
data class AnalyticsGoalList(
    /**
     * Total number of goals that matched your query.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * List of goals.
     */
    @SerializedName("goals")
    val goals: List<AnalyticsGoal>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "goals" to goals.map { it.toMap() } as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = AnalyticsGoalList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            goals = ((if (map.containsKey("goals")) map["goals"] else listOf<Any?>()) as List<Map<String, Any>>).map { AnalyticsGoal.from(map = it) },
        )
    }
}
