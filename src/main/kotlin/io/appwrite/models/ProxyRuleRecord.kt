package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * RuleRecord
 */
data class ProxyRuleRecord(
    /**
     * Record check ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Record check creation date in ISO 8601 format. The date the record type was first checked for the rule.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Record check update date in ISO 8601 format. The date DNS was last checked for this record.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * DNS record type. Possible values are "CNAME", "A", "AAAA", "CAA", or "TXT". A TXT record is the domain's ownership proof: it lives at `_appwrite.<name>` and holds the ID of the project the domain belongs to.
     */
    @SerializedName("type")
    val type: String,

    /**
     * Hostname the record was looked up for. A CAA record that blocks the certificate names the parent it was found on. A TXT record names the domain, and is looked up at `_appwrite.<name>`.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Value the record is expected to have.
     */
    @SerializedName("expected")
    val expected: String,

    /**
     * Values DNS returned for the record type when last checked, at most 10. Empty when none were found.
     */
    @SerializedName("current")
    val current: List<String>,

    /**
     * What each region saw, when the record was checked from several. A record some regions see and others do not yet is still propagating. Empty when it was checked from one region only.
     */
    @SerializedName("regions")
    var regions: List<ProxyRuleRecordRegion>?,

    /**
     * Check status. Possible values are "verified" when the expected value was found, "missing" when no record of the type exists yet, "mismatch" when records exist but none has the expected value, "misplaced" when no record exists but one was found at the domain followed by its zone, as DNS providers do when the full domain is entered as the host, or "failed" when the lookup itself failed.
     */
    @SerializedName("status")
    val status: String,

    /**
     * Why the check did not pass. Empty when verified.
     */
    @SerializedName("message")
    val message: String,

    /**
     * Whether the record must be verified on its own. Records that are not required are alternatives: the domain passes when any one of them is verified.
     */
    @SerializedName("required")
    val required: Boolean,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "type" to type as Any,
        "name" to name as Any,
        "expected" to expected as Any,
        "current" to current as Any,
        "regions" to regions?.map { it.toMap() } as Any?,
        "status" to status as Any,
        "message" to message as Any,
        "required" to required as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = ProxyRuleRecord(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            type = (if (map.containsKey("type")) map["type"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            expected = (if (map.containsKey("expected")) map["expected"] else "") as String,
            current = (if (map.containsKey("current")) map["current"] else listOf<Any?>()) as List<String>,
            regions = (map["regions"] as? List<Map<String, Any>>)?.map { ProxyRuleRecordRegion.from(map = it) },
            status = (if (map.containsKey("status")) map["status"] else "") as String,
            message = (if (map.containsKey("message")) map["message"] else "") as String,
            required = (if (map.containsKey("required")) map["required"] else false) as Boolean,
        )
    }
}
