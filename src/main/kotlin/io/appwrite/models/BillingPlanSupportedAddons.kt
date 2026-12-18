package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * BillingPlanSupportedAddons
 */
data class BillingPlanSupportedAddons(
    /**
     * Whether the plan supports BAA (Business Associate Agreement) addon
     */
    @SerializedName("baa")
    val baa: Boolean,

    /**
     * Whether the plan supports Premium Geo DB addon (project-level)
     */
    @SerializedName("premiumGeoDB")
    val premiumGeoDB: Boolean,

    /**
     * Whether the plan supports Premium Geo DB addon (organization-level)
     */
    @SerializedName("premiumGeoDBOrg")
    val premiumGeoDBOrg: Boolean,

    /**
     * Whether the plan supports the Single sign-on addon (project-level)
     */
    @SerializedName("sso")
    val sso: Boolean,

    /**
     * Whether the plan supports the Single sign-on addon (organization-level)
     */
    @SerializedName("ssoOrg")
    val ssoOrg: Boolean,

    /**
     * Whether the plan supports the backup and recovery addon
     */
    @SerializedName("backup_recovery")
    val backup_recovery: Boolean,

    /**
     * Whether the plan supports the LDAP addon (project-level)
     */
    @SerializedName("ldap")
    val ldap: Boolean,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "baa" to baa as Any,
        "premiumGeoDB" to premiumGeoDB as Any,
        "premiumGeoDBOrg" to premiumGeoDBOrg as Any,
        "sso" to sso as Any,
        "ssoOrg" to ssoOrg as Any,
        "backup_recovery" to backup_recovery as Any,
        "ldap" to ldap as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = BillingPlanSupportedAddons(
            baa = (if (map.containsKey("baa")) map["baa"] else false) as Boolean,
            premiumGeoDB = (if (map.containsKey("premiumGeoDB")) map["premiumGeoDB"] else false) as Boolean,
            premiumGeoDBOrg = (if (map.containsKey("premiumGeoDBOrg")) map["premiumGeoDBOrg"] else false) as Boolean,
            sso = (if (map.containsKey("sso")) map["sso"] else false) as Boolean,
            ssoOrg = (if (map.containsKey("ssoOrg")) map["ssoOrg"] else false) as Boolean,
            backup_recovery = (if (map.containsKey("backup_recovery")) map["backup_recovery"] else false) as Boolean,
            ldap = (if (map.containsKey("ldap")) map["ldap"] else false) as Boolean,
        )
    }
}
