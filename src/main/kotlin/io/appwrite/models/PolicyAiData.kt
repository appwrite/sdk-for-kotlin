package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Policy AI Data
 */
data class PolicyAiData(
    /**
     * Policy ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Whether models that may keep the data may be used.
     */
    @SerializedName("retention")
    val retention: Boolean,

    /**
     * Regions models must run in. Empty when any region is allowed.
     */
    @SerializedName("regions")
    val regions: List<io.appwrite.enums.AIRegion>,

    /**
     * Whether models that may train on the data may be used.
     */
    @SerializedName("training")
    val training: Boolean,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "retention" to retention as Any,
        "regions" to regions.map { it.value } as Any,
        "training" to training as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = PolicyAiData(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            retention = (if (map.containsKey("retention")) map["retention"] else true) as Boolean,
            regions = ((if (map.containsKey("regions")) map["regions"] else listOf<Any?>()) as List<*>).mapNotNull { value -> io.appwrite.enums.AIRegion.values().find { it.value == value } },
            training = (if (map.containsKey("training")) map["training"] else true) as Boolean,
        )
    }
}
