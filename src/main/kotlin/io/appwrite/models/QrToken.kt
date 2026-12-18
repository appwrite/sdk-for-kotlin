package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * QR Token
 */
data class QrToken(
    /**
     * QR token ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * QR token creation date in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * QR token secret. Only included when the token is created. Keep it on the device that is signing in: it reads the token status and, once the token is approved, it is exchanged for a session with the create session endpoint.
     */
    @SerializedName("secret")
    val secret: String,

    /**
     * URL to show as a QR code. It is the URL the token was created with, with the token ID added as the `tokenId` query parameter.
     */
    @SerializedName("url")
    val url: String,

    /**
     * Security phrase of the token. Empty if a security phrase was not requested when creating the token. Show it on both devices so the user can confirm they match before approving.
     */
    @SerializedName("phrase")
    val phrase: String,

    /**
     * QR token status. Possible values are: `pending`, `approved`, `rejected`, or `expired`.
     */
    @SerializedName("status")
    val status: String,

    /**
     * QR token expiration date in ISO 8601 format.
     */
    @SerializedName("expire")
    val expire: String,

    /**
     * IP in use when the token was created: the IP of the device that is signing in.
     */
    @SerializedName("ip")
    val ip: String,

    /**
     * Operating system code name. View list of [available options](https://github.com/appwrite/appwrite/blob/master/docs/lists/os.json).
     */
    @SerializedName("osCode")
    val osCode: String,

    /**
     * Operating system name.
     */
    @SerializedName("osName")
    val osName: String,

    /**
     * Operating system version.
     */
    @SerializedName("osVersion")
    val osVersion: String,

    /**
     * Client type.
     */
    @SerializedName("clientType")
    val clientType: String,

    /**
     * Client code name. View list of [available options](https://github.com/appwrite/appwrite/blob/master/docs/lists/clients.json).
     */
    @SerializedName("clientCode")
    val clientCode: String,

    /**
     * Client name.
     */
    @SerializedName("clientName")
    val clientName: String,

    /**
     * Client version.
     */
    @SerializedName("clientVersion")
    val clientVersion: String,

    /**
     * Client engine name.
     */
    @SerializedName("clientEngine")
    val clientEngine: String,

    /**
     * Client engine version.
     */
    @SerializedName("clientEngineVersion")
    val clientEngineVersion: String,

    /**
     * Device name.
     */
    @SerializedName("deviceName")
    val deviceName: String,

    /**
     * Device brand name.
     */
    @SerializedName("deviceBrand")
    val deviceBrand: String,

    /**
     * Device model name.
     */
    @SerializedName("deviceModel")
    val deviceModel: String,

    /**
     * Country two-character ISO 3166-1 alpha code.
     */
    @SerializedName("countryCode")
    val countryCode: String,

    /**
     * Country name.
     */
    @SerializedName("countryName")
    val countryName: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "secret" to secret as Any,
        "url" to url as Any,
        "phrase" to phrase as Any,
        "status" to status as Any,
        "expire" to expire as Any,
        "ip" to ip as Any,
        "osCode" to osCode as Any,
        "osName" to osName as Any,
        "osVersion" to osVersion as Any,
        "clientType" to clientType as Any,
        "clientCode" to clientCode as Any,
        "clientName" to clientName as Any,
        "clientVersion" to clientVersion as Any,
        "clientEngine" to clientEngine as Any,
        "clientEngineVersion" to clientEngineVersion as Any,
        "deviceName" to deviceName as Any,
        "deviceBrand" to deviceBrand as Any,
        "deviceModel" to deviceModel as Any,
        "countryCode" to countryCode as Any,
        "countryName" to countryName as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = QrToken(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            secret = (if (map.containsKey("secret")) map["secret"] else "") as String,
            url = (if (map.containsKey("url")) map["url"] else "") as String,
            phrase = (if (map.containsKey("phrase")) map["phrase"] else "") as String,
            status = (if (map.containsKey("status")) map["status"] else "pending") as String,
            expire = (if (map.containsKey("expire")) map["expire"] else "") as String,
            ip = (if (map.containsKey("ip")) map["ip"] else "") as String,
            osCode = (if (map.containsKey("osCode")) map["osCode"] else "") as String,
            osName = (if (map.containsKey("osName")) map["osName"] else "") as String,
            osVersion = (if (map.containsKey("osVersion")) map["osVersion"] else "") as String,
            clientType = (if (map.containsKey("clientType")) map["clientType"] else "") as String,
            clientCode = (if (map.containsKey("clientCode")) map["clientCode"] else "") as String,
            clientName = (if (map.containsKey("clientName")) map["clientName"] else "") as String,
            clientVersion = (if (map.containsKey("clientVersion")) map["clientVersion"] else "") as String,
            clientEngine = (if (map.containsKey("clientEngine")) map["clientEngine"] else "") as String,
            clientEngineVersion = (if (map.containsKey("clientEngineVersion")) map["clientEngineVersion"] else "") as String,
            deviceName = (if (map.containsKey("deviceName")) map["deviceName"] else "") as String,
            deviceBrand = (if (map.containsKey("deviceBrand")) map["deviceBrand"] else "") as String,
            deviceModel = (if (map.containsKey("deviceModel")) map["deviceModel"] else "") as String,
            countryCode = (if (map.containsKey("countryCode")) map["countryCode"] else "") as String,
            countryName = (if (map.containsKey("countryName")) map["countryName"] else "") as String,
        )
    }
}
