package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class QRTokenStatus(val value: String) {
    @SerializedName("approved")
    APPROVED("approved"),
    @SerializedName("rejected")
    REJECTED("rejected");

    override fun toString() = value
}
