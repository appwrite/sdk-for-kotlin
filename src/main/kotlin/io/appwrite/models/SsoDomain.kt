package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.enums.SsoDomainStatus
import io.appwrite.extensions.jsonCast

/**
 * SSODomain
 */
data class SsoDomain(
    /**
     * Domain ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Domain creation time in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Domain update time in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * ID of the team that claimed the domain.
     */
    @SerializedName("teamId")
    val teamId: String,

    /**
     * Domain, for example `example.com`.
     */
    @SerializedName("domain")
    val domain: String,

    /**
     * Whether the TXT record proved the team owns the domain: `unverified` or `verified`.
     */
    @SerializedName("status")
    val status: SsoDomainStatus,

    /**
     * Name of the TXT record that proves ownership of the domain.
     */
    @SerializedName("recordName")
    val recordName: String,

    /**
     * Value of the TXT record that proves ownership of the domain.
     */
    @SerializedName("recordValue")
    val recordValue: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "teamId" to teamId as Any,
        "domain" to domain as Any,
        "status" to status.value as Any,
        "recordName" to recordName as Any,
        "recordValue" to recordValue as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SsoDomain(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            teamId = (if (map.containsKey("teamId")) map["teamId"] else "") as String,
            domain = (if (map.containsKey("domain")) map["domain"] else "") as String,
            status = SsoDomainStatus.values().find { it.value == (if (map.containsKey("status")) map["status"] else "unverified") as String }!!,
            recordName = (if (map.containsKey("recordName")) map["recordName"] else "") as String,
            recordValue = (if (map.containsKey("recordValue")) map["recordValue"] else "") as String,
        )
    }
}
