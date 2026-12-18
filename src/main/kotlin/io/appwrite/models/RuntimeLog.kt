package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * RuntimeLog
 */
data class RuntimeLog(
    /**
     * Log ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Resource type: functions, sites or databases.
     */
    @SerializedName("resourceType")
    val resourceType: String,

    /**
     * Resource ID.
     */
    @SerializedName("resourceId")
    val resourceId: String,

    /**
     * Resource internal ID.
     */
    @SerializedName("resourceInternalId")
    val resourceInternalId: String,

    /**
     * Deployment ID. Empty for databases, which have no deployments.
     */
    @SerializedName("deploymentId")
    val deploymentId: String,

    /**
     * Region the runtime ran in when it wrote the log.
     */
    @SerializedName("region")
    val region: String,

    /**
     * Log timestamp.
     */
    @SerializedName("timestamp")
    val timestamp: String,

    /**
     * Log stream.
     */
    @SerializedName("stream")
    val stream: String,

    /**
     * Log message.
     */
    @SerializedName("message")
    val message: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "resourceType" to resourceType as Any,
        "resourceId" to resourceId as Any,
        "resourceInternalId" to resourceInternalId as Any,
        "deploymentId" to deploymentId as Any,
        "region" to region as Any,
        "timestamp" to timestamp as Any,
        "stream" to stream as Any,
        "message" to message as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = RuntimeLog(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            resourceType = (if (map.containsKey("resourceType")) map["resourceType"] else "") as String,
            resourceId = (if (map.containsKey("resourceId")) map["resourceId"] else "") as String,
            resourceInternalId = (if (map.containsKey("resourceInternalId")) map["resourceInternalId"] else "") as String,
            deploymentId = (if (map.containsKey("deploymentId")) map["deploymentId"] else "") as String,
            region = (if (map.containsKey("region")) map["region"] else "") as String,
            timestamp = (if (map.containsKey("timestamp")) map["timestamp"] else "") as String,
            stream = (if (map.containsKey("stream")) map["stream"] else "") as String,
            message = (if (map.containsKey("message")) map["message"] else "") as String,
        )
    }
}
