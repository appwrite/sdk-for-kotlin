package io.appwrite.enums

import com.google.gson.annotations.SerializedName

enum class AnalyticsGoalType(val value: String) {
    @SerializedName("event")
    EVENT("event"),
    @SerializedName("page")
    PAGE("page");

    override fun toString() = value
}
