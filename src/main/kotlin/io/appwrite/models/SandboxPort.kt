package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Sandbox port
 */
data class SandboxPort(
    /**
     * TCP port in the sandbox.
     */
    @SerializedName("port")
    val port: Long,

    /**
     * Whether something in the sandbox listens on the port, such as a dev server. Reported when ports are listed; false when a port is exposed.
     */
    @SerializedName("listening")
    val listening: Boolean,

    /**
     * Whether the port is reachable from the internet at its URL.
     */
    @SerializedName("exposed")
    val exposed: Boolean,

    /**
     * Public URL of an exposed port. Anyone with it can open the port, and only this port: it never grants access to commands in the sandbox. Empty when the port is not exposed.
     */
    @SerializedName("url")
    val url: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "port" to port as Any,
        "listening" to listening as Any,
        "exposed" to exposed as Any,
        "url" to url as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SandboxPort(
            port = ((if (map.containsKey("port")) map["port"] else 0) as Number).toLong(),
            listening = (if (map.containsKey("listening")) map["listening"] else false) as Boolean,
            exposed = (if (map.containsKey("exposed")) map["exposed"] else false) as Boolean,
            url = (if (map.containsKey("url")) map["url"] else "") as String,
        )
    }
}
