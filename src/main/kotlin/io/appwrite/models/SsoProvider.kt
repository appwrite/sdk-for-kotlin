package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.enums.SsoProviderType
import io.appwrite.extensions.jsonCast

/**
 * SSOProvider
 */
data class SsoProvider(
    /**
     * Identity provider ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Identity provider creation time in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Identity provider update time in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * ID of the team the identity provider signs people in to.
     */
    @SerializedName("teamId")
    val teamId: String,

    /**
     * Protocol the identity provider speaks.
     */
    @SerializedName("type")
    val type: SsoProviderType,

    /**
     * Name people see when they choose how to sign in.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Roles people get when they join the team through this identity provider.
     */
    @SerializedName("roles")
    val roles: List<String>,

    /**
     * Whether people can sign in through the identity provider.
     */
    @SerializedName("enabled")
    val enabled: Boolean,

    /**
     * Client ID of the OpenID Connect application registered at the identity provider.
     */
    @SerializedName("oidcClientId")
    val oidcClientId: String,

    /**
     * Whether an OpenID Connect client secret is stored. The secret itself is never returned.
     */
    @SerializedName("oidcClientSecretSet")
    val oidcClientSecretSet: Boolean,

    /**
     * OpenID Connect discovery URL.
     */
    @SerializedName("oidcWellKnownURL")
    val oidcWellKnownURL: String,

    /**
     * OpenID Connect authorization endpoint, overriding the one from the discovery URL.
     */
    @SerializedName("oidcAuthorizationURL")
    val oidcAuthorizationURL: String,

    /**
     * OpenID Connect token endpoint, overriding the one from the discovery URL.
     */
    @SerializedName("oidcTokenURL")
    val oidcTokenURL: String,

    /**
     * OpenID Connect user info endpoint, overriding the one from the discovery URL.
     */
    @SerializedName("oidcUserInfoURL")
    val oidcUserInfoURL: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "teamId" to teamId as Any,
        "type" to type.value as Any,
        "name" to name as Any,
        "roles" to roles as Any,
        "enabled" to enabled as Any,
        "oidcClientId" to oidcClientId as Any,
        "oidcClientSecretSet" to oidcClientSecretSet as Any,
        "oidcWellKnownURL" to oidcWellKnownURL as Any,
        "oidcAuthorizationURL" to oidcAuthorizationURL as Any,
        "oidcTokenURL" to oidcTokenURL as Any,
        "oidcUserInfoURL" to oidcUserInfoURL as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = SsoProvider(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            teamId = (if (map.containsKey("teamId")) map["teamId"] else "") as String,
            type = SsoProviderType.values().find { it.value == (if (map.containsKey("type")) map["type"] else "oidc") as String }!!,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            roles = (if (map.containsKey("roles")) map["roles"] else listOf<Any?>()) as List<String>,
            enabled = (if (map.containsKey("enabled")) map["enabled"] else false) as Boolean,
            oidcClientId = (if (map.containsKey("oidcClientId")) map["oidcClientId"] else "") as String,
            oidcClientSecretSet = (if (map.containsKey("oidcClientSecretSet")) map["oidcClientSecretSet"] else false) as Boolean,
            oidcWellKnownURL = (if (map.containsKey("oidcWellKnownURL")) map["oidcWellKnownURL"] else "") as String,
            oidcAuthorizationURL = (if (map.containsKey("oidcAuthorizationURL")) map["oidcAuthorizationURL"] else "") as String,
            oidcTokenURL = (if (map.containsKey("oidcTokenURL")) map["oidcTokenURL"] else "") as String,
            oidcUserInfoURL = (if (map.containsKey("oidcUserInfoURL")) map["oidcUserInfoURL"] else "") as String,
        )
    }
}
