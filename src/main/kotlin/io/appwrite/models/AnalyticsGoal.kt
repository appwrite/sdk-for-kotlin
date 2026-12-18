package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.enums.AnalyticsGoalType
import io.appwrite.extensions.jsonCast

/**
 * AnalyticsGoal
 */
data class AnalyticsGoal(
    /**
     * Goal ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Goal creation date in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Goal update date in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * ID of the analytics property the goal belongs to.
     */
    @SerializedName("propertyId")
    val propertyId: String,

    /**
     * Goal name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Goal type: `event` or `page`.
     */
    @SerializedName("type")
    val type: AnalyticsGoalType,

    /**
     * Custom event name an `event` goal completes on. Empty for a `page` goal.
     */
    @SerializedName("eventName")
    val eventName: String,

    /**
     * Path a `page` goal completes on. Empty for an `event` goal.
     */
    @SerializedName("pagePath")
    val pagePath: String,

    /**
     * Custom prop filters the completing event must also match.
     */
    @SerializedName("queries")
    val queries: List<String>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "propertyId" to propertyId as Any,
        "name" to name as Any,
        "type" to type.value as Any,
        "eventName" to eventName as Any,
        "pagePath" to pagePath as Any,
        "queries" to queries as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = AnalyticsGoal(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            propertyId = (if (map.containsKey("propertyId")) map["propertyId"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            type = AnalyticsGoalType.values().find { it.value == (if (map.containsKey("type")) map["type"] else "event") as String }!!,
            eventName = (if (map.containsKey("eventName")) map["eventName"] else "") as String,
            pagePath = (if (map.containsKey("pagePath")) map["pagePath"] else "") as String,
            queries = (if (map.containsKey("queries")) map["queries"] else listOf<Any?>()) as List<String>,
        )
    }
}
