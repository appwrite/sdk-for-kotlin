package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class ProxyRuleDeploymentResourceType(val value: String) {
    @SerializedName("function")
    FUNCTION("function"),
    @SerializedName("site")
    SITE("site"),
    @SerializedName("dedicatedDatabase")
    DEDICATEDDATABASE("dedicatedDatabase"),
    @SerializedName("sandbox")
    SANDBOX("sandbox");

    override fun toString() = value
}
