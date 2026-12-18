package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Addon
 */
data class BillingPlanAddon(
    /**
     * Addon seats
     */
    @SerializedName("seats")
    var seats: BillingPlanAddonDetails?,

    /**
     * Addon projects
     */
    @SerializedName("projects")
    var projects: BillingPlanAddonDetails?,

    /**
     * Addon synthetic checks
     */
    @SerializedName("probes")
    var probes: BillingPlanAddonDetails?,

    /**
     * Addon on-call responders
     */
    @SerializedName("responders")
    var responders: BillingPlanAddonDetails?,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "seats" to seats?.toMap() as Any?,
        "projects" to projects?.toMap() as Any?,
        "probes" to probes?.toMap() as Any?,
        "responders" to responders?.toMap() as Any?,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = BillingPlanAddon(
            seats = (map["seats"] as? Map<String, Any>)?.let { BillingPlanAddonDetails.from(map = it) },
            projects = (map["projects"] as? Map<String, Any>)?.let { BillingPlanAddonDetails.from(map = it) },
            probes = (map["probes"] as? Map<String, Any>)?.let { BillingPlanAddonDetails.from(map = it) },
            responders = (map["responders"] as? Map<String, Any>)?.let { BillingPlanAddonDetails.from(map = it) },
        )
    }
}
