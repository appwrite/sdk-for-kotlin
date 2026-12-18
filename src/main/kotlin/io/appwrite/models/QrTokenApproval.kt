package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * QR Token Approval
 */
data class QrTokenApproval(
    /**
     * QR token ID.
     */
    @SerializedName("tokenId")
    val tokenId: String,

    /**
     * QR token status. Possible values are: `pending`, `approved`, `rejected`, or `expired`.
     */
    @SerializedName("status")
    val status: String,

    /**
     * ID of the user who approved the token. Empty unless the token is approved.
     */
    @SerializedName("userId")
    val userId: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "tokenId" to tokenId as Any,
        "status" to status as Any,
        "userId" to userId as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = QrTokenApproval(
            tokenId = (if (map.containsKey("tokenId")) map["tokenId"] else "") as String,
            status = (if (map.containsKey("status")) map["status"] else "pending") as String,
            userId = (if (map.containsKey("userId")) map["userId"] else "") as String,
        )
    }
}
