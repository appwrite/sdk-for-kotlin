package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * paymentMethod
 */
data class PaymentMethod(
    /**
     * Payment Method ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Payment method creation time in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Payment method update date in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * Payment method permissions. [Learn more about permissions](/docs/permissions).
     */
    @SerializedName("\$permissions")
    val permissions: List<String>,

    /**
     * Payment method ID from the payment provider
     */
    @SerializedName("providerMethodId")
    val providerMethodId: String,

    /**
     * Client secret hash for payment setup
     */
    @SerializedName("clientSecret")
    val clientSecret: String,

    /**
     * User ID from the payment provider.
     */
    @SerializedName("providerUserId")
    val providerUserId: String,

    /**
     * ID of the Team.
     */
    @SerializedName("userId")
    val userId: String,

    /**
     * Expiry month of the payment method.
     */
    @SerializedName("expiryMonth")
    var expiryMonth: Long?,

    /**
     * Expiry year of the payment method.
     */
    @SerializedName("expiryYear")
    var expiryYear: Long?,

    /**
     * Last 4 digit of the payment method
     */
    @SerializedName("last4")
    var last4: String?,

    /**
     * Payment method brand
     */
    @SerializedName("brand")
    var brand: String?,

    /**
     * Name of the owner
     */
    @SerializedName("name")
    var name: String?,

    /**
     * Mandate ID of the payment method
     */
    @SerializedName("mandateId")
    var mandateId: String?,

    /**
     * Country of the payment method
     */
    @SerializedName("country")
    var country: String?,

    /**
     * State of the payment method
     */
    @SerializedName("state")
    var state: String?,

    /**
     * Billing address of the payment method: the one Appwrite stores for it, or else the one at the payment provider. Only returned when getting a single payment method; null when it has none, and always null when listing.
     */
    @SerializedName("billingAddress")
    var billingAddress: BillingAddress?,

    /**
     * Last payment error associated with the payment method.
     */
    @SerializedName("lastError")
    var lastError: String?,

    /**
     * True when it's the default payment method.
     */
    @SerializedName("default")
    val default: Boolean,

    /**
     * True when payment method has expired.
     */
    @SerializedName("expired")
    val expired: Boolean,

    /**
     * True when payment method has failed to process multiple times.
     */
    @SerializedName("failed")
    val failed: Boolean,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "\$permissions" to permissions as Any,
        "providerMethodId" to providerMethodId as Any,
        "clientSecret" to clientSecret as Any,
        "providerUserId" to providerUserId as Any,
        "userId" to userId as Any,
        "expiryMonth" to expiryMonth as Any?,
        "expiryYear" to expiryYear as Any?,
        "last4" to last4 as Any?,
        "brand" to brand as Any?,
        "name" to name as Any?,
        "mandateId" to mandateId as Any?,
        "country" to country as Any?,
        "state" to state as Any?,
        "billingAddress" to billingAddress?.toMap() as Any?,
        "lastError" to lastError as Any?,
        "default" to default as Any,
        "expired" to expired as Any,
        "failed" to failed as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = PaymentMethod(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            permissions = (if (map.containsKey("\$permissions")) map["\$permissions"] else listOf<Any?>()) as List<String>,
            providerMethodId = (if (map.containsKey("providerMethodId")) map["providerMethodId"] else "") as String,
            clientSecret = (if (map.containsKey("clientSecret")) map["clientSecret"] else "") as String,
            providerUserId = (if (map.containsKey("providerUserId")) map["providerUserId"] else "") as String,
            userId = (if (map.containsKey("userId")) map["userId"] else "") as String,
            expiryMonth = (map["expiryMonth"] as? Number)?.toLong(),
            expiryYear = (map["expiryYear"] as? Number)?.toLong(),
            last4 = map["last4"] as? String,
            brand = map["brand"] as? String,
            name = map["name"] as? String,
            mandateId = map["mandateId"] as? String,
            country = map["country"] as? String,
            state = map["state"] as? String,
            billingAddress = (map["billingAddress"] as? Map<String, Any>)?.let { BillingAddress.from(map = it) },
            lastError = map["lastError"] as? String,
            default = (if (map.containsKey("default")) map["default"] else false) as Boolean,
            expired = map["expired"] as Boolean,
            failed = map["failed"] as Boolean,
        )
    }
}
