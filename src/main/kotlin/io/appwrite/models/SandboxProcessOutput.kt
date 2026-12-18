package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox process output
 */
data class SandboxProcessOutput(
    /**
     * Output written since `offset`, stdout and stderr in the order written. For a terminal, the raw screen output including escape sequences.
     */
    @SerializedName("data")
    val data: String,

    /**
     * Byte offset `data` starts at. Later than the offset asked for when that output is no longer kept: a sandbox keeps the last 1 MiB of each process's output.
     */
    @SerializedName("offset")
    val offset: Long,

    /**
     * Byte offset to read from next.
     */
    @SerializedName("nextOffset")
    val nextOffset: Long,

    /**
     * Whether the process is still running. Once false and `data` is empty, all output has been read.
     */
    @SerializedName("running")
    val running: Boolean,

    /**
     * Exit code once the process has exited. Null while it runs.
     */
    @SerializedName("exitCode")
    var exitCode: Long?,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "data" to data as Any,
        "offset" to offset as Any,
        "nextOffset" to nextOffset as Any,
        "running" to running as Any,
        "exitCode" to exitCode as Any?,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxProcessOutput(
            data = (if (map.containsKey("data")) map["data"] else "") as String,
            offset = ((if (map.containsKey("offset")) map["offset"] else 0) as Number).toLong(),
            nextOffset = ((if (map.containsKey("nextOffset")) map["nextOffset"] else 0) as Number).toLong(),
            running = (if (map.containsKey("running")) map["running"] else false) as Boolean,
            exitCode = (map["exitCode"] as? Number)?.toLong(),
        )
    }
}
