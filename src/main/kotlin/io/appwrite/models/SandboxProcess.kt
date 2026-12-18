package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox process
 */
data class SandboxProcess(
    /**
     * Process ID, unique within its sandbox.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Command the process runs. Empty for a terminal running an interactive shell.
     */
    @SerializedName("command")
    val command: String,

    /**
     * Whether the process runs on a terminal.
     */
    @SerializedName("pty")
    val pty: Boolean,

    /**
     * Whether the process is still running.
     */
    @SerializedName("running")
    val running: Boolean,

    /**
     * Exit code once the process has exited, 128 plus the signal number when a signal killed it. Null while it runs.
     */
    @SerializedName("exitCode")
    var exitCode: Long?,

    /**
     * Terminal width in columns. 0 without a terminal.
     */
    @SerializedName("cols")
    val cols: Long,

    /**
     * Terminal height in rows. 0 without a terminal.
     */
    @SerializedName("rows")
    val rows: Long,

    /**
     * Process start date in ISO 8601 format.
     */
    @SerializedName("startedAt")
    val startedAt: String,

    /**
     * Process exit date in ISO 8601 format. Null while it runs.
     */
    @SerializedName("endedAt")
    var endedAt: String?,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "command" to command as Any,
        "pty" to pty as Any,
        "running" to running as Any,
        "exitCode" to exitCode as Any?,
        "cols" to cols as Any,
        "rows" to rows as Any,
        "startedAt" to startedAt as Any,
        "endedAt" to endedAt as Any?,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxProcess(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            command = (if (map.containsKey("command")) map["command"] else "") as String,
            pty = (if (map.containsKey("pty")) map["pty"] else false) as Boolean,
            running = (if (map.containsKey("running")) map["running"] else false) as Boolean,
            exitCode = (map["exitCode"] as? Number)?.toLong(),
            cols = ((if (map.containsKey("cols")) map["cols"] else 0) as Number).toLong(),
            rows = ((if (map.containsKey("rows")) map["rows"] else 0) as Number).toLong(),
            startedAt = (if (map.containsKey("startedAt")) map["startedAt"] else "") as String,
            endedAt = map["endedAt"] as? String,
        )
    }
}
