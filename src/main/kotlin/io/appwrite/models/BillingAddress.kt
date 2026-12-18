package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Address
 */
data class BillingAddress(
    /**
     * Region ID
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * User ID
     */
    @SerializedName("userId")
    val userId: String,

    /**
     * Street address
     */
    @SerializedName("streetAddress")
    val streetAddress: String,

    /**
     * Address line 2
     */
    @SerializedName("addressLine2")
    var addressLine2: String?,

    /**
     * Address country
     */
    @SerializedName("country")
    val country: String,

    /**
     * city
     */
    @SerializedName("city")
    val city: String,

    /**
     * state
     */
    @SerializedName("state")
    var state: String?,

    /**
     * postal code
     */
    @SerializedName("postalCode")
    var postalCode: String?,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "userId" to userId as Any,
        "streetAddress" to streetAddress as Any,
        "addressLine2" to addressLine2 as Any?,
        "country" to country as Any,
        "city" to city as Any,
        "state" to state as Any?,
        "postalCode" to postalCode as Any?,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = BillingAddress(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            userId = (if (map.containsKey("userId")) map["userId"] else "") as String,
            streetAddress = (if (map.containsKey("streetAddress")) map["streetAddress"] else "") as String,
            addressLine2 = map["addressLine2"] as? String,
            country = (if (map.containsKey("country")) map["country"] else "") as String,
            city = (if (map.containsKey("city")) map["city"] else "") as String,
            state = map["state"] as? String,
            postalCode = map["postalCode"] as? String,
        )
    }
}
