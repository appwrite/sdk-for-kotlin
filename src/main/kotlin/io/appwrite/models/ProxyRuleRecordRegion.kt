package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * RuleRecordRegion
 */
data class ProxyRuleRecordRegion(
    /**
     * Region ID.
     */
    @SerializedName("id")
    val id: String,

    /**
     * Region name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * What the region saw. Possible values are "verified" when it found the expected value, "missing" when it found no record of the type, "mismatch" when it found records without the expected value, or "failed" when its lookup failed.
     */
    @SerializedName("status")
    val status: String,

    /**
     * Values the region found for the record type, at most 10. Empty when it found none.
     */
    @SerializedName("current")
    val current: List<String>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "id" to id as Any,
        "name" to name as Any,
        "status" to status as Any,
        "current" to current as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = ProxyRuleRecordRegion(
            id = (if (map.containsKey("id")) map["id"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            status = (if (map.containsKey("status")) map["status"] else "") as String,
            current = (if (map.containsKey("current")) map["current"] else listOf<Any?>()) as List<String>,
        )
    }
}
