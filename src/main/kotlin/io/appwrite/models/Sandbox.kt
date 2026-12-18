package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox
 */
data class Sandbox(
    /**
     * Sandbox ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Sandbox creation date in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Sandbox update date in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * Image the sandbox runs.
     */
    @SerializedName("image")
    val image: String,

    /**
     * CPU and memory size of the sandbox.
     */
    @SerializedName("specification")
    val specification: String,

    /**
     * Sandbox status. Possible values: creating, ready, failed, stopping, stopped, starting, deleting. A stopped sandbox keeps its files and starts again on the next call that uses it.
     */
    @SerializedName("status")
    val status: String,

    /**
     * URL the sandbox serves its own exec, files and processes API on, for direct access without going through Appwrite. Anyone holding it can run commands in the sandbox, so treat it as a secret. Empty in lists, and until the sandbox is ready.
     */
    @SerializedName("url")
    val url: String,

    /**
     * Maximum duration of one request to the sandbox URL, in seconds. 0 means no limit.
     */
    @SerializedName("timeout")
    val timeout: Long,

    /**
     * Seconds without traffic after which the sandbox is stopped.
     */
    @SerializedName("idleTimeout")
    val idleTimeout: Long,

    /**
     * When the sandbox was last stopped, in ISO 8601 format. Empty while it runs.
     */
    @SerializedName("stoppedAt")
    var stoppedAt: String?,

    /**
     * Size in bytes of the files the sandbox saved when it last stopped.
     */
    @SerializedName("storage")
    val storage: Long,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "image" to image as Any,
        "specification" to specification as Any,
        "status" to status as Any,
        "url" to url as Any,
        "timeout" to timeout as Any,
        "idleTimeout" to idleTimeout as Any,
        "stoppedAt" to stoppedAt as Any?,
        "storage" to storage as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = Sandbox(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            image = (if (map.containsKey("image")) map["image"] else "") as String,
            specification = (if (map.containsKey("specification")) map["specification"] else "") as String,
            status = (if (map.containsKey("status")) map["status"] else "") as String,
            url = (if (map.containsKey("url")) map["url"] else "") as String,
            timeout = ((if (map.containsKey("timeout")) map["timeout"] else 0) as Number).toLong(),
            idleTimeout = ((if (map.containsKey("idleTimeout")) map["idleTimeout"] else 0) as Number).toLong(),
            stoppedAt = map["stoppedAt"] as? String,
            storage = ((if (map.containsKey("storage")) map["storage"] else 0) as Number).toLong(),
        )
    }
}
