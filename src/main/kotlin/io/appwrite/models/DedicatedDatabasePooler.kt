package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * PoolerConfig
 */
data class DedicatedDatabasePooler(
    /**
     * Whether connection pooling is enabled.
     */
    @SerializedName("enabled")
    val enabled: Boolean,

    /**
     * Connection pool mode. Possible values: transaction (releases connections back to pool after each transaction), session (holds connections for the entire client session).
     */
    @SerializedName("mode")
    val mode: String,

    /**
     * Client-connection ceiling the pooler accepts. Enforced on MySQL and MariaDB; on PostgreSQL the pooler has no client cap, so this reports the database's advertised networkMaxConnections and cannot be set here.
     */
    @SerializedName("maxConnections")
    val maxConnections: Long,

    /**
     * Default pool size per user.
     */
    @SerializedName("defaultPoolSize")
    val defaultPoolSize: Long,

    /**
     * Pooler listening port.
     */
    @SerializedName("port")
    val port: Long,

    /**
     * Whether SELECTs are routed to HA replicas while writes and locked reads stay on the primary. Active only when HA is enabled.
     */
    @SerializedName("readWriteSplitting")
    val readWriteSplitting: Boolean,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "enabled" to enabled as Any,
        "mode" to mode as Any,
        "maxConnections" to maxConnections as Any,
        "defaultPoolSize" to defaultPoolSize as Any,
        "port" to port as Any,
        "readWriteSplitting" to readWriteSplitting as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = DedicatedDatabasePooler(
            enabled = (if (map.containsKey("enabled")) map["enabled"] else false) as Boolean,
            mode = (if (map.containsKey("mode")) map["mode"] else "transaction") as String,
            maxConnections = ((if (map.containsKey("maxConnections")) map["maxConnections"] else 100) as Number).toLong(),
            defaultPoolSize = ((if (map.containsKey("defaultPoolSize")) map["defaultPoolSize"] else 20) as Number).toLong(),
            port = ((if (map.containsKey("port")) map["port"] else 6432) as Number).toLong(),
            readWriteSplitting = (if (map.containsKey("readWriteSplitting")) map["readWriteSplitting"] else false) as Boolean,
        )
    }
}
