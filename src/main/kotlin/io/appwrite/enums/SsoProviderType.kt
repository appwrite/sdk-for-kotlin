package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class SsoProviderType(val value: String) {
    @SerializedName("oidc")
    OIDC("oidc");

    override fun toString() = value
}
