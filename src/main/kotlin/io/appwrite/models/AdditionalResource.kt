package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * AdditionalResource
 */
data class AdditionalResource(
    /**
     * Resource name
     */
    @SerializedName("name")
    val name: String,

    /**
     * Resource unit
     */
    @SerializedName("unit")
    val unit: String,

    /**
     * Price currency
     */
    @SerializedName("currency")
    val currency: String,

    /**
     * Price
     */
    @SerializedName("price")
    val price: Double,

    /**
     * Resource value
     */
    @SerializedName("value")
    val value: Long,

    /**
     * Number of base units in one billed unit, such as bytes in a GB. Set only for resources measured in a smaller unit than they are billed in.
     */
    @SerializedName("multiplier")
    var multiplier: Long?,

    /**
     * Description on invoice
     */
    @SerializedName("invoiceDesc")
    val invoiceDesc: String,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "name" to name as Any,
        "unit" to unit as Any,
        "currency" to currency as Any,
        "price" to price as Any,
        "value" to value as Any,
        "multiplier" to multiplier as Any?,
        "invoiceDesc" to invoiceDesc as Any,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = AdditionalResource(
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            unit = (if (map.containsKey("unit")) map["unit"] else "") as String,
            currency = (if (map.containsKey("currency")) map["currency"] else "") as String,
            price = ((if (map.containsKey("price")) map["price"] else 0.0) as Number).toDouble(),
            value = ((if (map.containsKey("value")) map["value"] else 0) as Number).toLong(),
            multiplier = (map["multiplier"] as? Number)?.toLong(),
            invoiceDesc = (if (map.containsKey("invoiceDesc")) map["invoiceDesc"] else "") as String,
        )
    }
}
