package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox execution
 */
data class SandboxExecution(
    /**
     * Exit code of the command. 124 when the timeout killed it.
     */
    @SerializedName("exitCode")
    val exitCode: Long,

    /**
     * Standard output of the command, up to 1 MiB.
     */
    @SerializedName("stdout")
    val stdout: String,

    /**
     * Standard error of the command, up to 1 MiB.
     */
    @SerializedName("stderr")
    val stderr: String,

    /**
     * Whether stdout or stderr went past 1 MiB and was cut. Write large output to a file, or run the command as a process and read its output.
     */
    @SerializedName("truncated")
    val truncated: Boolean,

    /**
     * How long the command ran, in seconds.
     */
    @SerializedName("duration")
    val duration: Double,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "exitCode" to exitCode as Any,
        "stdout" to stdout as Any,
        "stderr" to stderr as Any,
        "truncated" to truncated as Any,
        "duration" to duration as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxExecution(
            exitCode = ((if (map.containsKey("exitCode")) map["exitCode"] else 0) as Number).toLong(),
            stdout = (if (map.containsKey("stdout")) map["stdout"] else "") as String,
            stderr = (if (map.containsKey("stderr")) map["stderr"] else "") as String,
            truncated = (if (map.containsKey("truncated")) map["truncated"] else false) as Boolean,
            duration = ((if (map.containsKey("duration")) map["duration"] else 0.0) as Number).toDouble(),
        )
    }
}
