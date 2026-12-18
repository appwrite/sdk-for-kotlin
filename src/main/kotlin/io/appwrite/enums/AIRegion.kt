package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class AIRegion(val value: String) {
    @SerializedName("eu")
    EU("eu"),
    @SerializedName("us")
    US("us"),
    @SerializedName("uk")
    UK("uk"),
    @SerializedName("ca")
    CA("ca"),
    @SerializedName("au")
    AU("au"),
    @SerializedName("jp")
    JP("jp"),
    @SerializedName("sg")
    SG("sg"),
    @SerializedName("in")
    IN("in");

    override fun toString() = value
}
