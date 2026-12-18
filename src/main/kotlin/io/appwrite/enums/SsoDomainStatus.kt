package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class SsoDomainStatus(val value: String) {
    @SerializedName("unverified")
    UNVERIFIED("unverified"),
    @SerializedName("verified")
    VERIFIED("verified");

    override fun toString() = value
}
