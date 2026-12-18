package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * AnalyticsMetricList
 */
data class AnalyticsMetricList(
    /**
     * Total number of metric rows returned.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * Metric rows: one per time bucket, one per dimension value, or a single row for the flat aggregate.
     */
    @SerializedName("metrics")
    val metrics: List<AnalyticsMetric>,

    /**
     * Start of the window read, in ISO 8601. Later than requested when the range reached past the plan's data retention.
     */
    @SerializedName("startAt")
    val startAt: String,

    /**
     * End of the window read, in ISO 8601.
     */
    @SerializedName("endAt")
    val endAt: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "total" to total as Any,
        "metrics" to metrics.map { it.toMap() } as Any,
        "startAt" to startAt as Any,
        "endAt" to endAt as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = AnalyticsMetricList(
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            metrics = ((if (map.containsKey("metrics")) map["metrics"] else listOf<Any?>()) as List<Map<String, Any>>).map { AnalyticsMetric.from(map = it) },
            startAt = (if (map.containsKey("startAt")) map["startAt"] else "") as String,
            endAt = (if (map.containsKey("endAt")) map["endAt"] else "") as String,
        )
    }
}
